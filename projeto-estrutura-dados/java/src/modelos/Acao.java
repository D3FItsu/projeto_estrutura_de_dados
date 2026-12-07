package modelos;

public class Acao {
    private TipoAcao tipo;
    private Tarefa tarefa;
    private StatusTarefa statusAnterior; 
    private StatusTarefa statusNovo;     

    public Acao(TipoAcao tipo, Tarefa tarefa, StatusTarefa statusAnterior, StatusTarefa statusNovo) {
        this.tipo = tipo;
        this.tarefa = tarefa;
        this.statusAnterior = statusAnterior;
        this.statusNovo = statusNovo;
    }

    public TipoAcao getTipo() {
        return tipo;
    }

    public Tarefa getTarefa() {
        return tarefa;
    }

    public StatusTarefa getStatusAnterior() {
        return statusAnterior;
    }

    public StatusTarefa getStatusNovo() {
        return statusNovo;
    }

    public String toString() {
        return tipo + " - " + tarefa.getTitulo();
    }
}
