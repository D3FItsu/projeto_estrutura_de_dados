package modelos;

public class Tarefa {
    private int id;
    private String titulo;
    private Prioridade prioridade;
    private StatusTarefa status;

    public Tarefa(int id, String titulo, Prioridade prioridade) {
        this.id = id;
        this.titulo = titulo;
        this.prioridade = prioridade;
        this.status = StatusTarefa.PENDENTE; 
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }

    public String toString() {
        return "#" + id + " | " + titulo + " | " + prioridade + " | " + status;
    }
}
