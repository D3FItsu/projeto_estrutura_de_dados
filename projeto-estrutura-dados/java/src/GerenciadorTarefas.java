import estruturas.Pilha;
import modelos.*;

public class GerenciadorTarefas {
    private Tarefa[] tarefas = new Tarefa[10];
    private int quantidade = 0;  
    private int proximoId = 1;

    private Pilha pilhaUndo = new Pilha();
    private Pilha pilhaRedo = new Pilha();

    

    public Tarefa adicionar(String titulo, Prioridade prioridade) {
        Tarefa tarefa = new Tarefa(proximoId, titulo, prioridade);
        proximoId++;
        inserirNoArray(tarefa);

        pilhaUndo.empilhar(new Acao(TipoAcao.ADICIONAR, tarefa, null, null));
        pilhaRedo.limpar(); 
        return tarefa;
    }

    public boolean remover(int id) {
        int posicao = buscarPosicao(id);
        if (posicao == -1) {
            return false;
        }
        Tarefa tarefa = tarefas[posicao];
        removerDoArray(posicao);

        pilhaUndo.empilhar(new Acao(TipoAcao.REMOVER, tarefa, null, null));
        pilhaRedo.limpar();
        return true;
    }

    public boolean mudarStatus(int id, StatusTarefa novoStatus) {
        int posicao = buscarPosicao(id);
        if (posicao == -1) {
            return false;
        }
        Tarefa tarefa = tarefas[posicao];
        StatusTarefa anterior = tarefa.getStatus();
        tarefa.setStatus(novoStatus);

        pilhaUndo.empilhar(new Acao(TipoAcao.MUDAR_STATUS, tarefa, anterior, novoStatus));
        pilhaRedo.limpar();
        return true;
    }

    
    public Tarefa[] buscarPorTitulo(String texto) {
        Tarefa[] encontradas = new Tarefa[quantidade];
        int total = 0;
        for (int i = 0; i < quantidade; i++) {
            String titulo = tarefas[i].getTitulo().toLowerCase();
            if (titulo.contains(texto.toLowerCase())) {
                encontradas[total] = tarefas[i];
                total++;
            }
        }
        
        Tarefa[] resultado = new Tarefa[total];
        for (int i = 0; i < total; i++) {
            resultado[i] = encontradas[i];
        }
        return resultado;
    }

   
    public void ordenarPorPrioridade() {
        for (int i = 0; i < quantidade - 1; i++) {
            int posMaior = i;
            for (int j = i + 1; j < quantidade; j++) {
                if (tarefas[j].getPrioridade().ordinal() > tarefas[posMaior].getPrioridade().ordinal()) {
                    posMaior = j;
                }
            }
            Tarefa aux = tarefas[i];
            tarefas[i] = tarefas[posMaior];
            tarefas[posMaior] = aux;
        }
    }

    public void listar() {
        if (quantidade == 0) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }
        for (int i = 0; i < quantidade; i++) {
            System.out.println(tarefas[i]);
        }
    }

    public Acao desfazer() {
        Acao acao = pilhaUndo.desempilhar();
        if (acao == null) {
            return null;
        }

        switch (acao.getTipo()) {
            case ADICIONAR:
                removerDoArray(buscarPosicao(acao.getTarefa().getId()));
                break;
            case REMOVER:
                inserirNoArray(acao.getTarefa());
                break;
            case MUDAR_STATUS:
                acao.getTarefa().setStatus(acao.getStatusAnterior());
                break;
        }

        pilhaRedo.empilhar(acao);
        return acao;
    }

    
    public Acao refazer() {
        Acao acao = pilhaRedo.desempilhar();
        if (acao == null) {
            return null;
        }

        switch (acao.getTipo()) {
            case ADICIONAR:
                inserirNoArray(acao.getTarefa());
                break;
            case REMOVER:
                removerDoArray(buscarPosicao(acao.getTarefa().getId()));
                break;
            case MUDAR_STATUS:
                acao.getTarefa().setStatus(acao.getStatusNovo());
                break;
        }

        pilhaUndo.empilhar(acao);
        return acao;
    }

    public Acao topoUndo() {
        return pilhaUndo.consultarTopo();
    }

    public Acao topoRedo() {
        return pilhaRedo.consultarTopo();
    }

    public int tamanhoUndo() {
        return pilhaUndo.tamanho();
    }

    public int tamanhoRedo() {
        return pilhaRedo.tamanho();
    }

   

   
    private int buscarPosicao(int id) {
        for (int i = 0; i < quantidade; i++) {
            if (tarefas[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    
    private void inserirNoArray(Tarefa tarefa) {
        if (quantidade == tarefas.length) {
            Tarefa[] novo = new Tarefa[tarefas.length * 2];
            for (int i = 0; i < quantidade; i++) {
                novo[i] = tarefas[i];
            }
            tarefas = novo;
        }
        tarefas[quantidade] = tarefa;
        quantidade++;
    }

  
    private void removerDoArray(int posicao) {
        if (posicao == -1) {
            return;
        }
        for (int i = posicao; i < quantidade - 1; i++) {
            tarefas[i] = tarefas[i + 1];
        }
        quantidade--;
        tarefas[quantidade] = null;
    }
}
