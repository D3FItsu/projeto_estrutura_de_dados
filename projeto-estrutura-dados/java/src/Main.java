import modelos.*;
import java.util.Scanner;

public class Main {
    static Scanner teclado = new Scanner(System.in);
    static GerenciadorTarefas gerenciador = new GerenciadorTarefas();

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenu();
            opcao = lerNumero("Escolha: ");
            executarOpcao(opcao);
        } while (opcao != 0);
        System.out.println("Programa encerrado.");
    }

    static void mostrarMenu() {
        System.out.println();
        System.out.println("===== GERENCIADOR DE TAREFAS =====");
        System.out.println("1 - Adicionar tarefa");
        System.out.println("2 - Listar tarefas");
        System.out.println("3 - Mudar status de uma tarefa");
        System.out.println("4 - Remover tarefa");
        System.out.println("5 - Buscar por titulo");
        System.out.println("6 - Ordenar por prioridade");
        System.out.println("7 - Desfazer");
        System.out.println("8 - Refazer");
        System.out.println("9 - Ver topo das pilhas");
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
            case 0:
                break;
            default:
                System.out.println("Opcao invalida.");
        }
    }

    static void adicionar() {
        System.out.print("Titulo: ");
        String titulo = teclado.nextLine().trim();
        if (titulo.equals("")) {
            System.out.println("O titulo nao pode ser vazio.");
            return;
        }

        int p = 0;
        while (p < 1 || p > 3) {
            System.out.println("Prioridade: 1 - BAIXA, 2 - MEDIA, 3 - ALTA");
            p = lerNumero("Escolha: ");
        }
        Prioridade prioridade = Prioridade.values()[p - 1];

        Tarefa tarefa = gerenciador.adicionar(titulo, prioridade);
        System.out.println("Tarefa adicionada: " + tarefa);
    }

    static void mudarStatus() {
        int id = lerNumero("ID da tarefa: ");
        System.out.println("1 - PENDENTE, 2 - EM_ANDAMENTO, 3 - CONCLUIDA");
        int opcao = lerNumero("Novo status: ");
        if (opcao < 1 || opcao > 3) {
            System.out.println("Status invalido.");
            return;
        }

        StatusTarefa status = StatusTarefa.values()[opcao - 1];
        if (gerenciador.mudarStatus(id, status)) {
            System.out.println("Status alterado.");
        } else {
            System.out.println("Tarefa nao encontrada.");
        }
    }

    static void remover() {
        int id = lerNumero("ID da tarefa: ");
        if (gerenciador.remover(id)) {
            System.out.println("Tarefa removida.");
        } else {
            System.out.println("Tarefa nao encontrada.");
        }
    }

    static void buscar() {
        System.out.print("Digite parte do titulo: ");
        String texto = teclado.nextLine().trim();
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

    
    static int lerNumero(String mensagem) {
        System.out.print(mensagem);
        String linha = teclado.nextLine().trim();
        try {
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
