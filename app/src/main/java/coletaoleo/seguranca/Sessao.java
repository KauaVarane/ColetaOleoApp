package coletaoleo.seguranca;

import coletaoleo.entidade.Usuario;

public class Sessao {
    private static Usuario usuario;

    private Sessao() {
    }

    public static void iniciar(Usuario u) {
        usuario = u;
    }

    public static void encerrar() {
        usuario = null;
    }

    public static Usuario getUsuario() {
        return usuario;
    }

    public static boolean admin() {
        return usuario != null && usuario.getPerfil() == Perfil.ADMIN;
    }
}
