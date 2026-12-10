package coletaoleo.controle;

import coletaoleo.dao.PontoColetaDAO;
import coletaoleo.dao.PontoColetaDAOImpl;
import coletaoleo.entidade.PontoColeta;
import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class PontoColetaControle {
    private ObservableList<PontoColeta> lista = FXCollections.observableArrayList();
    private PontoColetaDAO dao = new PontoColetaDAOImpl();

    private LongProperty id = new SimpleLongProperty(0);
    private StringProperty nome = new SimpleStringProperty("");
    private StringProperty endereco = new SimpleStringProperty("");
    private StringProperty bairro = new SimpleStringProperty("");
    private StringProperty responsavel = new SimpleStringProperty("");
    private StringProperty telefone = new SimpleStringProperty("");
    private StringProperty capacidade = new SimpleStringProperty("");
    private StringProperty horario = new SimpleStringProperty("");

    private StringProperty erroNome = new SimpleStringProperty("");
    private StringProperty erroEndereco = new SimpleStringProperty("");
    private StringProperty erroBairro = new SimpleStringProperty("");
    private StringProperty erroResponsavel = new SimpleStringProperty("");
    private StringProperty erroTelefone = new SimpleStringProperty("");
    private StringProperty erroCapacidade = new SimpleStringProperty("");
    private StringProperty erroHorario = new SimpleStringProperty("");

    public void pesquisarTodos() {
        lista.setAll( dao.pesquisarTodos() );
    }

    public boolean salvar() {
        if (!validar()) {
            return false;
        }
        PontoColeta p = new PontoColeta();
        p.setId( id.get() );
        p.setNome( valor(nome) );
        p.setEndereco( valor(endereco) );
        p.setBairro( valor(bairro) );
        p.setResponsavel( valor(responsavel) );
        p.setTelefone( valor(telefone) );
        p.setCapacidadeLitros( Validador.numero(valor(capacidade)) );
        p.setHorario( valor(horario) );
        if (id.get() == 0) {
            dao.salvar( p );
        } else {
            dao.atualizar( p );
        }
        pesquisarTodos();
        return true;
    }

    private boolean validar() {
        boolean ok = true;
        ok &= checar( erroNome, Validador.obrigatorio(valor(nome), "Nome", 3, 100) );
        ok &= checar( erroEndereco, Validador.obrigatorio(valor(endereco), "Endereço", 5, 150) );
        ok &= checar( erroBairro, Validador.obrigatorio(valor(bairro), "Bairro", 2, 80) );
        ok &= checar( erroResponsavel, Validador.nome(valor(responsavel), "Responsável") );
        ok &= checar( erroTelefone, Validador.telefone(valor(telefone)) );
        ok &= checar( erroCapacidade, Validador.litros(valor(capacidade), "Capacidade", 100000) );
        ok &= checar( erroHorario, Validador.opcional(valor(horario), "Horário", 50) );
        return ok;
    }

    private boolean checar( StringProperty campoErro, String mensagem ) {
        campoErro.set( mensagem == null ? "" : mensagem );
        return mensagem == null;
    }

    private String valor( StringProperty campo ) {
        return campo.get().trim();
    }

    public void editar( PontoColeta p ) {
        limparCampos();
        id.set( p.getId() );
        nome.set( p.getNome() );
        endereco.set( p.getEndereco() );
        bairro.set( p.getBairro() );
        responsavel.set( p.getResponsavel() );
        telefone.set( p.getTelefone() );
        capacidade.set( String.valueOf(p.getCapacidadeLitros()) );
        horario.set( p.getHorario() );
    }

    public void excluir( PontoColeta p ) {
        dao.excluir( p.getId() );
        pesquisarTodos();
    }

    public void limparCampos() {
        id.set( 0 );
        nome.set( "" );
        endereco.set( "" );
        bairro.set( "" );
        responsavel.set( "" );
        telefone.set( "" );
        capacidade.set( "" );
        horario.set( "" );

        erroNome.set( "" );
        erroEndereco.set( "" );
        erroBairro.set( "" );
        erroResponsavel.set( "" );
        erroTelefone.set( "" );
        erroCapacidade.set( "" );
        erroHorario.set( "" );
    }

    public ObservableList<PontoColeta> getLista() {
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

    public StringProperty enderecoProperty() {
        return endereco;
    }

    public StringProperty erroEnderecoProperty() {
        return erroEndereco;
    }

    public StringProperty bairroProperty() {
        return bairro;
    }

    public StringProperty erroBairroProperty() {
        return erroBairro;
    }

    public StringProperty responsavelProperty() {
        return responsavel;
    }

    public StringProperty erroResponsavelProperty() {
        return erroResponsavel;
    }

    public StringProperty telefoneProperty() {
        return telefone;
    }

    public StringProperty erroTelefoneProperty() {
        return erroTelefone;
    }

    public StringProperty capacidadeProperty() {
        return capacidade;
    }

    public StringProperty erroCapacidadeProperty() {
        return erroCapacidade;
    }

    public StringProperty horarioProperty() {
        return horario;
    }

    public StringProperty erroHorarioProperty() {
        return erroHorario;
    }
}
