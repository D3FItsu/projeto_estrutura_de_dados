package modelos;

public class No {
    private Tarefa dado;
    private No proximo;

    public No(Tarefa dado) {
        this.dado = dado;
        this.proximo = null;
    }

    public Tarefa getDado() {
        return dado;
    }

    public No getProximo() {
        return proximo;
    }

    public void setProximo(No proximo) {
        this.proximo = proximo;
    }
}
