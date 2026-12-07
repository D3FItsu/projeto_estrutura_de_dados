package estruturas;

import modelos.No;
import modelos.Tarefa;

public class Fila {
    private No inicio; 
    private No fim;   
    private int tamanho;

    public Fila() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void enfileirar(Tarefa tarefa) {
        No novo = new No(tarefa);
        if (estaVazia()) {
            inicio = novo;
        } else {
            fim.setProximo(novo);
        }
        fim = novo;
        tamanho++;
    }

    public Tarefa desenfileirar() {
        if (estaVazia()) {
            return null;
        }
        Tarefa tarefa = inicio.getDado();
        inicio = inicio.getProximo();
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return tarefa;
    }

    public Tarefa consultarInicio() {
        if (estaVazia()) {
            return null;
        }
        return inicio.getDado();
    }

    public boolean contem(int id) {
        No atual = inicio;
        while (atual != null) {
            if (atual.getDado().getId() == id) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int tamanho() {
        return tamanho;
    }

    public void listar() {
        No atual = inicio;
        int posicao = 1;
        while (atual != null) {
            System.out.println(posicao + "o - " + atual.getDado());
            atual = atual.getProximo();
            posicao++;
        }
    }
}
