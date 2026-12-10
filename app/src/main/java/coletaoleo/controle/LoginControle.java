package coletaoleo.controle;

import coletaoleo.dao.UsuarioDAO;
import coletaoleo.dao.UsuarioDAOImpl;
import coletaoleo.entidade.Usuario;
import coletaoleo.seguranca.Senha;
import coletaoleo.seguranca.Sessao;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class LoginControle {
    private UsuarioDAO dao = new UsuarioDAOImpl();
    private StringProperty login = new SimpleStringProperty("");
    private StringProperty senha = new SimpleStringProperty("");
    private StringProperty erro = new SimpleStringProperty("");

    public boolean entrar() {
        String mensagem = autenticar( login.get().trim(), senha.get() );
        if (mensagem != null) {
            erro.set( mensagem );
            return false;
        }
        return true;
    }

    private String autenticar( String usuario, String senhaDigitada ) {
        if (usuario.isEmpty()) {
            return "Informe o usuário";
        }
        if (senhaDigitada.isEmpty()) {
            return "Informe a senha";
        }
        Usuario u = dao.porLogin( usuario );
        if (u == null || !u.getSenhaHash().equalsIgnoreCase(Senha.hash(senhaDigitada))) {
            return "Usuário ou senha inválidos";
        }
        if (!u.isAtivo()) {
            return "Usuário inativo";
        }
        Sessao.iniciar( u );
        return null;
    }

    public StringProperty loginProperty() {
        return login;
    }

    public StringProperty senhaProperty() {
        return senha;
    }

    public StringProperty erroProperty() {
        return erro;
    }
}
