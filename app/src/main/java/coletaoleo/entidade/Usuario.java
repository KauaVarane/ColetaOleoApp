package coletaoleo.entidade;

import coletaoleo.seguranca.Perfil;

public class Usuario {
    private long id;
    private String login;
    private String senhaHash;
    private Perfil perfil;
    private String nome;
    private String email;
    private boolean ativo;

    public long getId() {
        return this.id;
    }
    public void setId(long valor) {
        this.id = valor;
    }

    public String getLogin() {
        return this.login;
    }
    public void setLogin(String valor) {
        this.login = valor;
    }

    public String getSenhaHash() {
        return this.senhaHash;
    }
    public void setSenhaHash(String valor) {
        this.senhaHash = valor;
    }

    public Perfil getPerfil() {
        return this.perfil;
    }
    public void setPerfil(Perfil valor) {
        this.perfil = valor;
    }

    public String getNome() {
        return this.nome;
    }
    public void setNome(String valor) {
        this.nome = valor;
    }

    public String getEmail() {
        return this.email;
    }
    public void setEmail(String valor) {
        this.email = valor;
    }

    public boolean isAtivo() {
        return this.ativo;
    }
    public void setAtivo(boolean valor) {
        this.ativo = valor;
    }
}
