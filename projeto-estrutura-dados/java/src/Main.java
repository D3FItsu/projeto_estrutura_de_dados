import modelos.*;
import util.Entrada;

public class Main {
    static GerenciadorTarefas gerenciador = new GerenciadorTarefas();

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = Entrada.lerNumero("Escolha: ");
            executarOpcao(opcao);
        } while (opcao != 0);
        System.out.println("Programa encerrado.");
    }

    static void mostrarMenu() {
        System.out.println();
        System.out.println("===== GERENCIADOR DE TAREFAS =====");
        System.out.println("--- Tarefas (array) ---");
        System.out.println("1 - Adicionar tarefa");
        System.out.println("2 - Listar tarefas");
        System.out.println("3 - Mudar status de uma tarefa");
        System.out.println("4 - Remover tarefa");
        System.out.println("5 - Buscar por titulo");
        System.out.println("6 - Ordenar por prioridade");
        System.out.println("--- Desfazer / Refazer (pilhas) ---");
        System.out.println("7 - Desfazer");
        System.out.println("8 - Refazer");
        System.out.println("9 - Ver topo das pilhas");
        System.out.println("--- Fila de execucao ---");
        System.out.println("10 - Agendar tarefa (entra na fila)");
        System.out.println("11 - Ver fila");
        System.out.println("12 - Executar proxima da fila");
        System.out.println("--- Historico de concluidas (lista) ---");
        System.out.println("13 - Ver historico");
        System.out.println("14 - Buscar no historico por ID");
        System.out.println("15 - Remover do historico");
        System.out.println("--- Outros ---");
        System.out.println("16 - Relatorio por status");
        System.out.println("17 - Rodar testes das estruturas");
        System.out.println("0 - Sair");
    }

    static void executarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                adicionar();
                break;
            case 2:
                gerenciador.listar();
                break;
            case 3:
                mudarStatus();
                break;
            case 4:
                remover();
                break;
            case 5:
                buscar();
                break;
            case 6:
                gerenciador.ordenarPorPrioridade();
                System.out.println("Tarefas ordenadas.");
                break;
            case 7:
                desfazer();
                break;
            case 8:
                refazer();
                break;
            case 9:
                verTopos();
                break;
            case 10:
                agendar();
                break;
            case 11:
                gerenciador.listarFila();
                break;
            case 12:
                executarProxima();
                break;
            case 13:
                gerenciador.listarConcluidas();
                break;
            case 14:
                buscarNoHistorico();
                break;
            case 15:
                removerDoHistorico();
                break;
            case 16:
                mostrarRelatorio();
                break;
            case 17:
                TesteEstruturas.executar();
                break;
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    static void adicionar() {
        String titulo = Entrada.lerTexto("Titulo: ");
        if (titulo.equals("")) {
            System.out.println("O titulo nao pode ser vazio.");
            return;
        }
        Prioridade prioridade = Entrada.lerPrioridade();

        Tarefa tarefa = gerenciador.adicionar(titulo, prioridade);
        System.out.println("Tarefa adicionada: " + tarefa);
    }

    static void mudarStatus() {
        int id = Entrada.lerNumero("ID da tarefa: ");
        StatusTarefa status = Entrada.lerStatus();
        if (status == null) {
            System.out.println("Status invalido.");
            return;
        }

        if (gerenciador.mudarStatus(id, status)) {
            System.out.println("Status alterado.");
        } else {
            System.out.println("Tarefa nao encontrada.");
        }
    }

    static void remover() {
        int id = Entrada.lerNumero("ID da tarefa: ");
        if (gerenciador.remover(id)) {
            System.out.println("Tarefa removida.");
        } else {
            System.out.println("Tarefa nao encontrada.");
        }
    }

    static void buscar() {
        String texto = Entrada.lerTexto("Digite parte do titulo: ");
        Tarefa[] encontradas = gerenciador.buscarPorTitulo(texto);

        if (encontradas.length == 0) {
            System.out.println("Nenhuma tarefa encontrada.");
            return;
        }
        for (int i = 0; i < encontradas.length; i++) {
            System.out.println(encontradas[i]);
        }
    }

    static void desfazer() {
        Acao acao = gerenciador.desfazer();
        if (acao == null) {
            System.out.println("Nao ha nada para desfazer.");
        } else {
            System.out.println("Desfeito: " + acao);
        }
    }

    static void refazer() {
        Acao acao = gerenciador.refazer();
        if (acao == null) {
            System.out.println("Nao ha nada para refazer.");
        } else {
            System.out.println("Refeito: " + acao);
        }
    }

    static void verTopos() {
        Acao undo = gerenciador.topoUndo();
        Acao redo = gerenciador.topoRedo();

        System.out.print("Pilha de desfazer (" + gerenciador.tamanhoUndo() + " itens) - topo: ");
        System.out.println(undo == null ? "vazia" : undo);
        System.out.print("Pilha de refazer (" + gerenciador.tamanhoRedo() + " itens) - topo: ");
        System.out.println(redo == null ? "vazia" : redo);
    }

    static void agendar() {
        int id = Entrada.lerNumero("ID da tarefa: ");
        int resultado = gerenciador.agendar(id);

        if (resultado == GerenciadorTarefas.AGENDADA) {
            System.out.println("Tarefa agendada. Posicao na fila: " + gerenciador.tamanhoFila());
        } else if (resultado == GerenciadorTarefas.JA_NA_FILA) {
            System.out.println("Essa tarefa ja esta na fila.");
        } else if (resultado == GerenciadorTarefas.JA_CONCLUIDA) {
            System.out.println("Essa tarefa ja esta concluida.");
        } else {
            System.out.println("Tarefa nao encontrada.");
        }
    }

    static void executarProxima() {
        Tarefa tarefa = gerenciador.executarProxima();
        if (tarefa == null) {
            System.out.println("Nao ha tarefas na fila para executar.");
        } else {
            System.out.println("Executada e concluida: " + tarefa);
            System.out.println("(o desfazer/refazer foi limpo)");
        }
    }

    static void buscarNoHistorico() {
        int id = Entrada.lerNumero("ID da tarefa: ");
        Tarefa tarefa = gerenciador.buscarConcluidaPorId(id);
        if (tarefa == null) {
            System.out.println("Tarefa nao esta no historico.");
        } else {
            System.out.println("Encontrada: " + tarefa);
        }
    }

    static void removerDoHistorico() {
        int id = Entrada.lerNumero("ID da tarefa: ");
        if (gerenciador.removerDoHistorico(id)) {
            System.out.println("Removida do historico.");
        } else {
            System.out.println("Tarefa nao esta no historico.");
        }
    }

    static void mostrarRelatorio() {
        System.out.println("Total de tarefas: " + gerenciador.totalTarefas());
        StatusTarefa[] todos = StatusTarefa.values();
        for (int i = 0; i < todos.length; i++) {
            System.out.println(todos[i] + ": " + gerenciador.contarPorStatus(todos[i]));
        }
        System.out.println("No historico de concluidas: " + gerenciador.tamanhoHistorico());
    }
}
