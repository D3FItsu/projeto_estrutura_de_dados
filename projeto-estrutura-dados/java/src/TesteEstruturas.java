import estruturas.Fila;
import estruturas.ListaEncadeada;
import estruturas.Pilha;
import modelos.*;
import util.Relatorio;


public class TesteEstruturas {
    static int total = 0;
    static int acertos = 0;

    public static void main(String[] args) {
        executar();
    }

    public static void executar() {
        total = 0;
        acertos = 0;
        System.out.println();
        System.out.println("===== TESTES DAS ESTRUTURAS =====");

        testarPilha();
        testarFila();
        testarLista();
        testarRecursao();
        testarGerenciador();

        System.out.println("-----------------------------------");
        System.out.println("Resultado: " + acertos + " de " + total + " testes passaram.");
    }

    static void verificar(String descricao, boolean condicao) {
        total++;
        if (condicao) {
            acertos++;
            System.out.println("[OK]     " + descricao);
        } else {
            System.out.println("[FALHOU] " + descricao);
        }
    }

    static void testarPilha() {
        System.out.println("\n-- Pilha (LIFO) --");
        Tarefa t = new Tarefa(1, "Teste", Prioridade.BAIXA);
        Pilha pilha = new Pilha();
        verificar("pilha nova esta vazia", pilha.estaVazia());

        pilha.empilhar(new Acao(TipoAcao.ADICIONAR, t, null, null));
        pilha.empilhar(new Acao(TipoAcao.REMOVER, t, null, null));
        pilha.empilhar(new Acao(TipoAcao.MUDAR_STATUS, t, StatusTarefa.PENDENTE, StatusTarefa.CONCLUIDA));
        verificar("tamanho depois de 3 empilhar e 3", pilha.tamanho() == 3);
        verificar("topo e o ultimo empilhado", pilha.consultarTopo().getTipo() == TipoAcao.MUDAR_STATUS);
        verificar("consultar topo nao remove", pilha.tamanho() == 3);
        verificar("desempilhar devolve o ultimo (MUDAR_STATUS)", pilha.desempilhar().getTipo() == TipoAcao.MUDAR_STATUS);
        verificar("depois devolve REMOVER", pilha.desempilhar().getTipo() == TipoAcao.REMOVER);

        for (int i = 0; i < 15; i++) {
            pilha.empilhar(new Acao(TipoAcao.ADICIONAR, t, null, null));
        }
        verificar("pilha cresce alem da capacidade inicial", pilha.tamanho() == 16);
        pilha.limpar();
        verificar("limpar deixa a pilha vazia", pilha.estaVazia());
        verificar("desempilhar na pilha vazia devolve null", pilha.desempilhar() == null);
    }

    static void testarFila() {
        System.out.println("\n-- Fila (FIFO) --");
        Fila fila = new Fila();
        Tarefa a = new Tarefa(1, "A", Prioridade.BAIXA);
        Tarefa b = new Tarefa(2, "B", Prioridade.MEDIA);
        Tarefa c = new Tarefa(3, "C", Prioridade.ALTA);

        verificar("fila nova esta vazia", fila.estaVazia());
        fila.enfileirar(a);
        fila.enfileirar(b);
        fila.enfileirar(c);
        verificar("tamanho depois de 3 enfileirar e 3", fila.tamanho() == 3);
        verificar("inicio e o primeiro que entrou", fila.consultarInicio() == a);
        verificar("desenfileirar devolve A primeiro", fila.desenfileirar() == a);
        verificar("depois devolve B", fila.desenfileirar() == b);
        verificar("contem(3) e verdadeiro", fila.contem(3));
        verificar("contem(1) e falso (ja saiu)", !fila.contem(1));
        verificar("depois devolve C", fila.desenfileirar() == c);
        verificar("fila fica vazia", fila.estaVazia());
        verificar("desenfileirar na fila vazia devolve null", fila.desenfileirar() == null);

        fila.enfileirar(a);
        verificar("fila funciona de novo depois de esvaziar", fila.desenfileirar() == a);
    }

    static void testarLista() {
        System.out.println("\n-- Lista encadeada --");
        ListaEncadeada lista = new ListaEncadeada();
        Tarefa a = new Tarefa(1, "A", Prioridade.BAIXA);
        Tarefa b = new Tarefa(2, "B", Prioridade.MEDIA);
        Tarefa c = new Tarefa(3, "C", Prioridade.ALTA);

        verificar("lista nova esta vazia", lista.estaVazia());
        lista.inserirNoFim(a);
        lista.inserirNoFim(b);
        lista.inserirNoFim(c);
        verificar("contar (recursivo) devolve 3", lista.contar() == 3);
        verificar("buscar (recursivo) acha o id 2", lista.buscarPorId(2) == b);
        verificar("buscar id que nao existe devolve null", lista.buscarPorId(99) == null);
        verificar("remover o do meio (id 2)", lista.removerPorId(2));
        verificar("depois de remover, buscar id 2 devolve null", lista.buscarPorId(2) == null);
        verificar("remover o primeiro (id 1)", lista.removerPorId(1));
        verificar("remover o ultimo (id 3)", lista.removerPorId(3));
        verificar("lista ficou vazia", lista.estaVazia() && lista.contar() == 0);
        verificar("remover id inexistente devolve false", !lista.removerPorId(1));
    }

    static void testarRecursao() {
        System.out.println("\n-- Recursao (contar por status no array) --");
        Tarefa[] vetor = new Tarefa[5];
        vetor[0] = new Tarefa(1, "A", Prioridade.BAIXA);
        vetor[1] = new Tarefa(2, "B", Prioridade.BAIXA);
        vetor[2] = new Tarefa(3, "C", Prioridade.BAIXA);
        vetor[1].setStatus(StatusTarefa.CONCLUIDA);
        vetor[2].setStatus(StatusTarefa.CONCLUIDA);

        // so as 3 primeiras posicoes estao preenchidas
        verificar("2 concluidas", Relatorio.contarPorStatus(vetor, 3, 0, StatusTarefa.CONCLUIDA) == 2);
        verificar("1 pendente", Relatorio.contarPorStatus(vetor, 3, 0, StatusTarefa.PENDENTE) == 1);
        verificar("0 em andamento", Relatorio.contarPorStatus(vetor, 3, 0, StatusTarefa.EM_ANDAMENTO) == 0);
        verificar("array vazio devolve 0", Relatorio.contarPorStatus(vetor, 0, 0, StatusTarefa.PENDENTE) == 0);
    }

    static void testarGerenciador() {
        System.out.println("\n-- Gerenciador (tudo integrado) --");
        GerenciadorTarefas g = new GerenciadorTarefas();
        Tarefa t1 = g.adicionar("Estudar", Prioridade.ALTA);
        Tarefa t2 = g.adicionar("Treinar", Prioridade.BAIXA);

        verificar("agendar tarefa existente", g.agendar(t1.getId()) == GerenciadorTarefas.AGENDADA);
        verificar("agendar a mesma de novo e recusado", g.agendar(t1.getId()) == GerenciadorTarefas.JA_NA_FILA);
        verificar("agendar id inexistente e recusado", g.agendar(99) == GerenciadorTarefas.NAO_ENCONTRADA);
        g.agendar(t2.getId());
        verificar("fila tem 2 tarefas", g.tamanhoFila() == 2);

        Tarefa executada = g.executarProxima();
        verificar("executa primeiro quem entrou primeiro", executada == t1);
        verificar("tarefa executada fica concluida", t1.getStatus() == StatusTarefa.CONCLUIDA);
        verificar("tarefa executada vai para o historico", g.buscarConcluidaPorId(t1.getId()) == t1);
        verificar("nao da para agendar tarefa concluida", g.agendar(t1.getId()) == GerenciadorTarefas.JA_CONCLUIDA);

        g.remover(t2.getId());
        verificar("tarefa removida e descartada da fila", g.executarProxima() == null);

        g.adicionar("Ler", Prioridade.MEDIA);
        g.desfazer();
        verificar("desfazer adicionar tira do array", g.totalTarefas() == 1);
        g.refazer();
        verificar("refazer adicionar traz de volta", g.totalTarefas() == 2);
        verificar("relatorio recursivo: 1 concluida", g.contarPorStatus(StatusTarefa.CONCLUIDA) == 1);
        verificar("relatorio recursivo: 1 pendente", g.contarPorStatus(StatusTarefa.PENDENTE) == 1);
        verificar("historico tem 1 tarefa", g.tamanhoHistorico() == 1);
        verificar("remover do historico", g.removerDoHistorico(t1.getId()));
        verificar("historico fica com 0", g.tamanhoHistorico() == 0);
    }
}
