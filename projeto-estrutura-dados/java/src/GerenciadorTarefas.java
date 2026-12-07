import estruturas.Fila;
import estruturas.ListaEncadeada;
import estruturas.Pilha;
import modelos.*;
import util.Relatorio;

public class GerenciadorTarefas {
    private Tarefa[] tarefas = new Tarefa[10];
    private int quantidade = 0;  
    private int proximoId = 1;

    private Pilha pilhaUndo = new Pilha();
    private Pilha pilhaRedo = new Pilha();

    private Fila filaExecucao = new Fila();
    private ListaEncadeada concluidas = new ListaEncadeada();

    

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

    public static final int AGENDADA = 0;
    public static final int NAO_ENCONTRADA = -1;
    public static final int JA_NA_FILA = -2;
    public static final int JA_CONCLUIDA = -3;

   
    public int agendar(int id) {
        int posicao = buscarPosicao(id);
        if (posicao == -1) {
            return NAO_ENCONTRADA;
        }
        Tarefa tarefa = tarefas[posicao];
        if (tarefa.getStatus() == StatusTarefa.CONCLUIDA) {
            return JA_CONCLUIDA;
        }
        if (filaExecucao.contem(id)) {
            return JA_NA_FILA;
        }
        filaExecucao.enfileirar(tarefa);
        return AGENDADA;
    }

    public Tarefa executarProxima() {
        while (!filaExecucao.estaVazia()) {
            Tarefa tarefa = filaExecucao.desenfileirar();
            if (buscarPosicao(tarefa.getId()) == -1) {
                continue; // foi removida, passa para a proxima da fila
            }
            tarefa.setStatus(StatusTarefa.CONCLUIDA);
            if (concluidas.buscarPorId(tarefa.getId()) == null) {
                concluidas.inserirNoFim(tarefa);
            }
            
            pilhaUndo.limpar();
            pilhaRedo.limpar();
            return tarefa;
        }
        return null;
    }

    public void listarFila() {
        if (filaExecucao.estaVazia()) {
            System.out.println("A fila de execucao esta vazia.");
            return;
        }
        filaExecucao.listar();
    }

    public int tamanhoFila() {
        return filaExecucao.tamanho();
    }

    public void listarConcluidas() {
        if (concluidas.estaVazia()) {
            System.out.println("Nenhuma tarefa concluida no historico.");
            return;
        }
        concluidas.listar();
    }

    public Tarefa buscarConcluidaPorId(int id) {
        return concluidas.buscarPorId(id);
    }

    public boolean removerDoHistorico(int id) {
        return concluidas.removerPorId(id);
    }

    public int tamanhoHistorico() {
        return concluidas.contar();
    }

     relatorio 

    public int contarPorStatus(StatusTarefa status) {
        return Relatorio.contarPorStatus(tarefas, quantidade, 0, status);
    }

    public int totalTarefas() {
        return quantidade;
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
