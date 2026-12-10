package coletaoleo.entidade;

import java.time.LocalDate;

public class Coleta {
    private long id;
    private long pontoColetaId;
    private LocalDate data;
    private double volumeLitros;
    private String tipoRecipiente;
    private String coletor;
    private String observacao;

    public long getId() {
        return this.id;
    }
    public void setId(long valor) {
        this.id = valor;
    }

    public long getPontoColetaId() {
        return this.pontoColetaId;
    }
    public void setPontoColetaId(long valor) {
        this.pontoColetaId = valor;
    }

    public LocalDate getData() {
        return this.data;
    }
    public void setData(LocalDate valor) {
        this.data = valor;
    }

    public double getVolumeLitros() {
        return this.volumeLitros;
    }
    public void setVolumeLitros(double valor) {
        this.volumeLitros = valor;
    }

    public String getTipoRecipiente() {
        return this.tipoRecipiente;
    }
    public void setTipoRecipiente(String valor) {
        this.tipoRecipiente = valor;
    }

    public String getColetor() {
        return this.coletor;
    }
    public void setColetor(String valor) {
        this.coletor = valor;
    }

    public String getObservacao() {
        return this.observacao;
    }
    public void setObservacao(String valor) {
        this.observacao = valor;
    }
}
