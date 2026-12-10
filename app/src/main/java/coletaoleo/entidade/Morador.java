package coletaoleo.entidade;

public class Morador {
    private long id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String endereco;
    private long pontoColetaId;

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

    public String getCpf() {
        return this.cpf;
    }
    public void setCpf(String valor) {
        this.cpf = valor;
    }

    public String getTelefone() {
        return this.telefone;
    }
    public void setTelefone(String valor) {
        this.telefone = valor;
    }

    public String getEmail() {
        return this.email;
    }
    public void setEmail(String valor) {
        this.email = valor;
    }

    public String getEndereco() {
        return this.endereco;
    }
    public void setEndereco(String valor) {
        this.endereco = valor;
    }

    public long getPontoColetaId() {
        return this.pontoColetaId;
    }
    public void setPontoColetaId(long valor) {
        this.pontoColetaId = valor;
    }
}
