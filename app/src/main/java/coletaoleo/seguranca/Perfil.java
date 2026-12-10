package coletaoleo.seguranca;

public enum Perfil {
    ADMIN("Administrador"),
    OPERADOR("Operador");

    private final String descricao;

    Perfil(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
