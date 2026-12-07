package util;

import modelos.StatusTarefa;
import modelos.Tarefa;

public class Relatorio {

    public static int contarPorStatus(Tarefa[] tarefas, int quantidade, int posicao, StatusTarefa status) {
        if (posicao >= quantidade) {
            return 0;
        }
        int conta = 0;
        if (tarefas[posicao].getStatus() == status) {
            conta = 1;
        }
        return conta + contarPorStatus(tarefas, quantidade, posicao + 1, status);
    }
}
