package coletaoleo.controle;

import coletaoleo.dao.ColetaDAO;
import coletaoleo.dao.ColetaDAOImpl;
import coletaoleo.dao.PontoColetaDAO;
import coletaoleo.dao.PontoColetaDAOImpl;
import coletaoleo.entidade.Coleta;
import coletaoleo.entidade.PontoColeta;
import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ColetaControle {
    private ObservableList<Coleta> lista = FXCollections.observableArrayList();
    private ColetaDAO dao = new ColetaDAOImpl();
    private ObservableList<PontoColeta> pontos = FXCollections.observableArrayList();
    private PontoColetaDAO pontoDao = new PontoColetaDAOImpl();

    private LongProperty id = new SimpleLongProperty(0);
    private ObjectProperty<PontoColeta> ponto = new SimpleObjectProperty<>();
    private StringProperty data = new SimpleStringProperty("");
    private StringProperty volume = new SimpleStringProperty("");
    private ObjectProperty<String> recipiente = new SimpleObjectProperty<>();
    private StringProperty coletor = new SimpleStringProperty("");
    private StringProperty observacao = new SimpleStringProperty("");

    private StringProperty erroPonto = new SimpleStringProperty("");
    private StringProperty erroData = new SimpleStringProperty("");
    private StringProperty erroVolume = new SimpleStringProperty("");
    private StringProperty erroRecipiente = new SimpleStringProperty("");
    private StringProperty erroColetor = new SimpleStringProperty("");
    private StringProperty erroObservacao = new SimpleStringProperty("");

    public void pesquisarTodos() {
        lista.setAll( dao.pesquisarTodos() );
    }

    public boolean salvar() {
        if (!validar()) {
            return false;
        }
        Coleta c = new Coleta();
        c.setId( id.get() );
        c.setPontoColetaId( ponto.get().getId() );
        c.setData( Validador.data(valor(data)) );
        c.setVolumeLitros( Validador.numero(valor(volume)) );
        c.setTipoRecipiente( recipiente.get() );
        c.setColetor( valor(coletor) );
        c.setObservacao( valor(observacao) );
        if (id.get() == 0) {
            dao.salvar( c );
        } else {
            dao.atualizar( c );
        }
        pesquisarTodos();
        return true;
    }

    private boolean validar() {
        boolean ok = true;
        ok &= checar( erroPonto, ponto.get() == null ? "Selecione o ponto de coleta" : null );
        ok &= checar( erroData, Validador.dataValida(valor(data)) );
        ok &= checar( erroVolume, Validador.litros(valor(volume), "Volume", 10000) );
        ok &= checar( erroRecipiente, recipiente.get() == null ? "Selecione o tipo de recipiente" : null );
        ok &= checar( erroColetor, Validador.nome(valor(coletor), "Coletor") );
        ok &= checar( erroObservacao, Validador.opcional(valor(observacao), "Observação", 200) );
        return ok;
    }

    private boolean checar( StringProperty campoErro, String mensagem ) {
        campoErro.set( mensagem == null ? "" : mensagem );
        return mensagem == null;
    }

    private String valor( StringProperty campo ) {
        return campo.get().trim();
    }

    public void editar( Coleta c ) {
        limparCampos();
        id.set( c.getId() );
        ponto.set( buscarPonto( c.getPontoColetaId() ) );
        data.set( c.getData().format(Validador.DATA) );
        volume.set( String.valueOf(c.getVolumeLitros()) );
        recipiente.set( c.getTipoRecipiente() );
        coletor.set( c.getColetor() );
        observacao.set( c.getObservacao() );
    }

    public void excluir( Coleta c ) {
        dao.excluir( c.getId() );
        pesquisarTodos();
    }

    public void limparCampos() {
        id.set( 0 );
        ponto.set( null );
        data.set( "" );
        volume.set( "" );
        recipiente.set( null );
        coletor.set( "" );
        observacao.set( "" );

        erroPonto.set( "" );
        erroData.set( "" );
        erroVolume.set( "" );
        erroRecipiente.set( "" );
        erroColetor.set( "" );
        erroObservacao.set( "" );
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

    public ObservableList<Coleta> getLista() {
        return lista;
    }

    public LongProperty idProperty() {
        return id;
    }

    public ObjectProperty<PontoColeta> pontoProperty() {
        return ponto;
    }

    public StringProperty erroPontoProperty() {
        return erroPonto;
    }

    public StringProperty dataProperty() {
        return data;
    }

    public StringProperty erroDataProperty() {
        return erroData;
    }

    public StringProperty volumeProperty() {
        return volume;
    }

    public StringProperty erroVolumeProperty() {
        return erroVolume;
    }

    public ObjectProperty<String> recipienteProperty() {
        return recipiente;
    }

    public StringProperty erroRecipienteProperty() {
        return erroRecipiente;
    }

    public StringProperty coletorProperty() {
        return coletor;
    }

    public StringProperty erroColetorProperty() {
        return erroColetor;
    }

    public StringProperty observacaoProperty() {
        return observacao;
    }

    public StringProperty erroObservacaoProperty() {
        return erroObservacao;
    }
}
