package util;

import modelos.Prioridade;
import modelos.StatusTarefa;
import java.util.Scanner;

public class Entrada {
    private static Scanner teclado = new Scanner(System.in);

    public static int lerNumero(String mensagem) {
        System.out.print(mensagem);
        String linha = teclado.nextLine().trim();
        try {
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return teclado.nextLine().trim();
    }

    public static Prioridade lerPrioridade() {
        int opcao = 0;
        while (opcao < 1 || opcao > 3) {
            System.out.println("Prioridade: 1 - BAIXA, 2 - MEDIA, 3 - ALTA");
            opcao = lerNumero("Escolha: ");
        }
        return Prioridade.values()[opcao - 1];
    }

    public static StatusTarefa lerStatus() {
        System.out.println("1 - PENDENTE, 2 - EM_ANDAMENTO, 3 - CONCLUIDA");
        int opcao = lerNumero("Novo status: ");
        if (opcao < 1 || opcao > 3) {
            return null;
        }
        return StatusTarefa.values()[opcao - 1];
    }
}
