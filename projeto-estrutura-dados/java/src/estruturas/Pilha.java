package estruturas;

import modelos.Acao;

public class Pilha {
    private Acao[] itens;
    private int topo; 

    public Pilha() {
        itens = new Acao[10];
        topo = 0;
    }
 
    public void empilhar(Acao acao) {
        if (topo == itens.length) {
            aumentarArray();
        }
        itens[topo] = acao;
        topo++;
    }

    public Acao desempilhar() {
        if (estaVazia()) {
            return null;
        }
        topo--;
        Acao acao = itens[topo];
        itens[topo] = null;
        return acao;
    }

    // Mostra quem esta no topo
    public Acao consultarTopo() {
        if (estaVazia()) {
            return null;
        }
        return itens[topo - 1];
    }

    public boolean estaVazia() {
        return topo == 0;
    }

    public int tamanho() {
        return topo;
    }

    public void limpar() {
        topo = 0;
    }

    private void aumentarArray() {
        Acao[] novo = new Acao[itens.length * 2];
        for (int i = 0; i < itens.length; i++) {
            novo[i] = itens[i];
        }
        itens = novo;
    }
}
