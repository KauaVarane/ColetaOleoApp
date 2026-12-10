package coletaoleo.controle;

import coletaoleo.dao.UsuarioDAO;
import coletaoleo.dao.UsuarioDAOImpl;
import coletaoleo.entidade.Usuario;
import coletaoleo.seguranca.Perfil;
import coletaoleo.seguranca.Senha;
import coletaoleo.seguranca.Sessao;
import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class UsuarioControle {
    private ObservableList<Usuario> lista = FXCollections.observableArrayList();
    private UsuarioDAO dao = new UsuarioDAOImpl();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty login = new SimpleStringProperty("");
    private StringProperty senha = new SimpleStringProperty("");
    private ObjectProperty<Perfil> perfil = new SimpleObjectProperty<>();
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty email = new SimpleStringProperty("");
    private ObjectProperty<String> ativo = new SimpleObjectProperty<>();

    private StringProperty erroLogin = new SimpleStringProperty("");
    private StringProperty erroSenha = new SimpleStringProperty("");
    private StringProperty erroPerfil = new SimpleStringProperty("");
    private StringProperty erroNome = new SimpleStringProperty("");
    private StringProperty erroEmail = new SimpleStringProperty("");
    private StringProperty erroAtivo = new SimpleStringProperty("");

    public void pesquisarTodos() {
        lista.setAll( dao.pesquisarTodos() );
    }

    public boolean salvar() {
        if (!validar()) {
            return false;
        }
        Usuario u = new Usuario();
        u.setId( id.get() );
        u.setLogin( valor(login) );
        u.setSenhaHash( gerarHash() );
        u.setPerfil( perfil.get() );
        u.setNome( valor(nome) );
        u.setEmail( valor(email) );
        u.setAtivo( ativo.get().equals("Sim") );
        if (id.get() == 0) {
            dao.salvar( u );
        } else {
            dao.atualizar( u );
        }
        pesquisarTodos();
        return true;
    }

    private boolean validar() {
        boolean ok = true;
        ok &= checar( erroLogin, validarLogin() );
        ok &= checar( erroSenha, Validador.senha(senha.get(), id.get() == 0) );
        ok &= checar( erroPerfil, perfil.get() == null ? "Selecione o perfil" : null );
        ok &= checar( erroNome, Validador.nome(valor(nome), "Nome") );
        ok &= checar( erroEmail, Validador.email(valor(email)) );
        ok &= checar( erroAtivo, validarAtivo() );
        return ok;
    }

    private boolean checar( StringProperty campoErro, String mensagem ) {
        campoErro.set( mensagem == null ? "" : mensagem );
        return mensagem == null;
    }

    private String valor( StringProperty campo ) {
        return campo.get().trim();
    }

    private String validarLogin() {
        String erro = Validador.login(valor(login));
        if (erro != null) {
            return erro;
        }
        for (Usuario u : lista) {
            if (u.getId() != id.get() && u.getLogin().equalsIgnoreCase(valor(login))) {
                return "Já existe um usuário com este login";
            }
        }
        return null;
    }

    private String validarAtivo() {
        boolean proprioUsuario = id.get() == Sessao.getUsuario().getId();
        if (proprioUsuario && ("Não".equals(ativo.get()) || perfil.get() == Perfil.OPERADOR)) {
            return "Você não pode desativar nem rebaixar o seu próprio usuário";
        }
        return ativo.get() == null ? "Selecione se o usuário está ativo" : null;
    }

    // senha em branco na edição mantém a atual
    private String gerarHash() {
        if (!senha.get().isEmpty()) {
            return Senha.hash(senha.get());
        }
        return lista.stream()
            .filter(u -> u.getId() == id.get())
            .findFirst()
            .orElseThrow()
            .getSenhaHash();
    }

    public void editar( Usuario u ) {
        limparCampos();
        id.set( u.getId() );
        login.set( u.getLogin() );
        senha.set( "" );
        perfil.set( u.getPerfil() );
        nome.set( u.getNome() );
        email.set( u.getEmail() );
        ativo.set( u.isAtivo() ? "Sim" : "Não" );
    }

    public String excluir( Usuario u ) {
        if (u.getId() == Sessao.getUsuario().getId()) {
            return "Você não pode excluir o seu próprio usuário";
        }
        dao.excluir( u.getId() );
        pesquisarTodos();
        return null;
    }

    public void limparCampos() {
        id.set( 0 );
        login.set( "" );
        senha.set( "" );
        perfil.set( null );
        nome.set( "" );
        email.set( "" );
        ativo.set( null );

        erroLogin.set( "" );
        erroSenha.set( "" );
        erroPerfil.set( "" );
        erroNome.set( "" );
        erroEmail.set( "" );
        erroAtivo.set( "" );
    }

    public ObservableList<Usuario> getLista() {
        return lista;
    }

    public LongProperty idProperty() {
        return id;
    }

    public StringProperty loginProperty() {
        return login;
    }

    public StringProperty erroLoginProperty() {
        return erroLogin;
    }

    public StringProperty senhaProperty() {
        return senha;
    }

    public StringProperty erroSenhaProperty() {
        return erroSenha;
    }

    public ObjectProperty<Perfil> perfilProperty() {
        return perfil;
    }

    public StringProperty erroPerfilProperty() {
        return erroPerfil;
    }

    public StringProperty nomeProperty() {
        return nome;
    }

    public StringProperty erroNomeProperty() {
        return erroNome;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public StringProperty erroEmailProperty() {
        return erroEmail;
    }

    public ObjectProperty<String> ativoProperty() {
        return ativo;
    }

    public StringProperty erroAtivoProperty() {
        return erroAtivo;
    }
}
