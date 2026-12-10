package coletaoleo.entidade;

public class PontoColeta {
    private long id;
    private String nome;
    private String endereco;
    private String bairro;
    private String responsavel;
    private String telefone;
    private double capacidadeLitros;
    private String horario;

    public long getId() {
        return this.id;
    }
    public void setId(long valor) {
        this.id = valor;
    }

    public String getNome() {
        return this.nome;
    }
    public void setNome(String valor) {
        this.nome = valor;
    }

    public String getEndereco() {
        return this.endereco;
    }
    public void setEndereco(String valor) {
        this.endereco = valor;
    }

    public String getBairro() {
        return this.bairro;
    }
    public void setBairro(String valor) {
        this.bairro = valor;
    }

    public String getResponsavel() {
        return this.responsavel;
    }
    public void setResponsavel(String valor) {
        this.responsavel = valor;
    }

    public String getTelefone() {
        return this.telefone;
    }
    public void setTelefone(String valor) {
        this.telefone = valor;
    }

    public double getCapacidadeLitros() {
        return this.capacidadeLitros;
    }
    public void setCapacidadeLitros(double valor) {
        this.capacidadeLitros = valor;
    }

    public String getHorario() {
        return this.horario;
    }
    public void setHorario(String valor) {
        this.horario = valor;
    }

    @Override
    public String toString() {
        return this.nome + " - " + this.bairro;
    }
}
