package coletaoleo.controle;

import coletaoleo.dao.MoradorDAO;
import coletaoleo.dao.MoradorDAOImpl;
import coletaoleo.dao.PontoColetaDAO;
import coletaoleo.dao.PontoColetaDAOImpl;
import coletaoleo.entidade.Morador;
import coletaoleo.entidade.PontoColeta;
import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MoradorControle {
    private ObservableList<Morador> lista = FXCollections.observableArrayList();
    private MoradorDAO dao = new MoradorDAOImpl();
    private ObservableList<PontoColeta> pontos = FXCollections.observableArrayList();
    private PontoColetaDAO pontoDao = new PontoColetaDAOImpl();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty cpf = new SimpleStringProperty("");
    private StringProperty telefone = new SimpleStringProperty("");
    private StringProperty email = new SimpleStringProperty("");
    private StringProperty endereco = new SimpleStringProperty("");
    private ObjectProperty<PontoColeta> ponto = new SimpleObjectProperty<>();

    private StringProperty erroNome = new SimpleStringProperty("");
    private StringProperty erroCpf = new SimpleStringProperty("");
    private StringProperty erroTelefone = new SimpleStringProperty("");
    private StringProperty erroEmail = new SimpleStringProperty("");
    private StringProperty erroEndereco = new SimpleStringProperty("");
    private StringProperty erroPonto = new SimpleStringProperty("");

    public void pesquisarTodos() {
        lista.setAll( dao.pesquisarTodos() );
    }

    public boolean salvar() {
        if (!validar()) {
            return false;
        }
        Morador m = new Morador();
        m.setId( id.get() );
        m.setNome( valor(nome) );
        m.setCpf( Validador.formatarCpf(valor(cpf)) );
        m.setTelefone( valor(telefone) );
        m.setEmail( valor(email) );
        m.setEndereco( valor(endereco) );
        m.setPontoColetaId( ponto.get().getId() );
        if (id.get() == 0) {
            dao.salvar( m );
        } else {
            dao.atualizar( m );
        }
        pesquisarTodos();
        return true;
    }

    private boolean validar() {
        boolean ok = true;
        ok &= checar( erroNome, Validador.nome(valor(nome), "Nome") );
        ok &= checar( erroCpf, validarCpf() );
        ok &= checar( erroTelefone, Validador.telefone(valor(telefone)) );
        ok &= checar( erroEmail, Validador.email(valor(email)) );
        ok &= checar( erroEndereco, Validador.obrigatorio(valor(endereco), "Endereço", 5, 150) );
        ok &= checar( erroPonto, ponto.get() == null ? "Selecione o ponto de coleta" : null );
        return ok;
    }

    private boolean checar( StringProperty campoErro, String mensagem ) {
        campoErro.set( mensagem == null ? "" : mensagem );
        return mensagem == null;
    }

    private String valor( StringProperty campo ) {
        return campo.get().trim();
    }

    private String validarCpf() {
        String erro = Validador.cpf(valor(cpf));
        if (erro != null) {
            return erro;
        }
        String digitado = Validador.digitos(valor(cpf));
        for (Morador m : lista) {
            if (m.getId() != id.get() && Validador.digitos(m.getCpf()).equals(digitado)) {
                return "Já existe um morador cadastrado com este CPF";
            }
        }
        return null;
    }

    public void editar( Morador m ) {
        limparCampos();
        id.set( m.getId() );
        nome.set( m.getNome() );
        cpf.set( m.getCpf() );
        telefone.set( m.getTelefone() );
        email.set( m.getEmail() );
        endereco.set( m.getEndereco() );
        ponto.set( buscarPonto( m.getPontoColetaId() ) );
    }

    public void excluir( Morador m ) {
        dao.excluir( m.getId() );
        pesquisarTodos();
    }

    public void limparCampos() {
        id.set( 0 );
        nome.set( "" );
        cpf.set( "" );
        telefone.set( "" );
        email.set( "" );
        endereco.set( "" );
        ponto.set( null );

        erroNome.set( "" );
        erroCpf.set( "" );
        erroTelefone.set( "" );
        erroEmail.set( "" );
        erroEndereco.set( "" );
        erroPonto.set( "" );
    }

    public void carregarPontos() {
        PontoColeta selecionado = ponto.get();
        pontos.setAll( pontoDao.pesquisarTodos() );
        if (selecionado != null) {
            ponto.set( buscarPonto( selecionado.getId() ) );
        }
    }

    public PontoColeta buscarPonto( long idPonto ) {
        for (PontoColeta p : pontos) {
            if (p.getId() == idPonto) {
                return p;
            }
        }
        return null;
    }

    public ObservableList<PontoColeta> getPontos() {
        return pontos;
    }

    public ObservableList<Morador> getLista() {
        return lista;
    }

    public LongProperty idProperty() {
        return id;
    }

    public StringProperty nomeProperty() {
        return nome;
    }

    public StringProperty erroNomeProperty() {
        return erroNome;
    }

    public StringProperty cpfProperty() {
        return cpf;
    }

    public StringProperty erroCpfProperty() {
        return erroCpf;
    }

    public StringProperty telefoneProperty() {
        return telefone;
    }

    public StringProperty erroTelefoneProperty() {
        return erroTelefone;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public StringProperty erroEmailProperty() {
        return erroEmail;
    }

    public StringProperty enderecoProperty() {
        return endereco;
    }

    public StringProperty erroEnderecoProperty() {
        return erroEndereco;
    }

    public ObjectProperty<PontoColeta> pontoProperty() {
        return ponto;
    }

    public StringProperty erroPontoProperty() {
        return erroPonto;
    }
}
