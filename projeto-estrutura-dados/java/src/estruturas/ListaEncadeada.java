package estruturas;

import modelos.No;
import modelos.Tarefa;

public class ListaEncadeada {
    private No primeiro;
    private int tamanho;

    public ListaEncadeada() {
        primeiro = null;
        tamanho = 0;
    }

    public void inserirNoFim(Tarefa tarefa) {
        No novo = new No(tarefa);
        if (primeiro == null) {
            primeiro = novo;
        } else {
            No atual = primeiro;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novo);
        }
        tamanho++;
    }

    public boolean removerPorId(int id) {
        No anterior = null;
        No atual = primeiro;
        while (atual != null) {
            if (atual.getDado().getId() == id) {
                if (anterior == null) {
                    primeiro = atual.getProximo();
                } else {
                    anterior.setProximo(atual.getProximo());
                }
                tamanho--;
                return true;
            }
            anterior = atual;
            atual = atual.getProximo();
        }
        return false;
    }

    public Tarefa buscarPorId(int id) {
        return buscarRecursivo(primeiro, id);
    }

    private Tarefa buscarRecursivo(No atual, int id) {
        if (atual == null) {
            return null; // chegou no fim e nao achou
        }
        if (atual.getDado().getId() == id) {
            return atual.getDado();
        }
        return buscarRecursivo(atual.getProximo(), id);
    }

    public int contar() {
        return contarRecursivo(primeiro);
    }

    private int contarRecursivo(No atual) {
        if (atual == null) {
            return 0;
        }
        return 1 + contarRecursivo(atual.getProximo());
    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia() {
        return primeiro == null;
    }

    public void listar() {
        No atual = primeiro;
        while (atual != null) {
            System.out.println(atual.getDado());
            atual = atual.getProximo();
        }
    }
}
