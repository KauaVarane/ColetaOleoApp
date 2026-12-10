package coletaoleo.fronteira;

import coletaoleo.controle.ColetaControle;
import coletaoleo.controle.Validador;
import coletaoleo.dao.DaoException;
import coletaoleo.entidade.Coleta;
import coletaoleo.entidade.PontoColeta;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.StringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class ColetaTela extends BorderPane {

    private ColetaControle control = new ColetaControle();
    private TableView<Coleta> table = new TableView<>();

    public ColetaTela() {
        GridPane form = new GridPane();
        form.setHgap( 8 );
        form.setVgap( 4 );
        form.setPadding( new Insets(10) );

        TextField txtId = new TextField();
        txtId.setEditable( false );
        txtId.setPrefWidth( 300 );
        txtId.textProperty().bind(
            Bindings.when( control.idProperty().isEqualTo(0) )
                .then("")
                .otherwise( control.idProperty().asString() )
        );
        form.add( new Label("Id:"), 0, 0 );
        form.add( txtId, 1, 0 );

        ComboBox<PontoColeta> cmbPonto = new ComboBox<>();
        cmbPonto.setItems( control.getPontos() );
        cmbPonto.valueProperty().bindBidirectional( control.pontoProperty() );
        cmbPonto.setPrefWidth( 300 );
        form.add( new Label("Ponto de coleta:"), 0, 1 );
        form.add( cmbPonto, 1, 1 );
        form.add( criarLabelErro( control.erroPontoProperty() ), 2, 1 );

        TextField txtData = new TextField();
        txtData.setPromptText("dd/mm/aaaa");
        txtData.textProperty().bindBidirectional( control.dataProperty() );
        txtData.setPrefWidth( 300 );
        form.add( new Label("Data:"), 0, 2 );
        form.add( txtData, 1, 2 );
        form.add( criarLabelErro( control.erroDataProperty() ), 2, 2 );

        TextField txtVolume = new TextField();
        txtVolume.setPromptText("litros");
        txtVolume.textProperty().bindBidirectional( control.volumeProperty() );
        txtVolume.setPrefWidth( 300 );
        form.add( new Label("Volume (L):"), 0, 3 );
        form.add( txtVolume, 1, 3 );
        form.add( criarLabelErro( control.erroVolumeProperty() ), 2, 3 );

        ComboBox<String> cmbRecipiente = new ComboBox<>();
        cmbRecipiente.getItems().addAll("Garrafa PET", "Galão", "Tambor", "Outro");
        cmbRecipiente.valueProperty().bindBidirectional( control.recipienteProperty() );
        cmbRecipiente.setPrefWidth( 300 );
        form.add( new Label("Tipo de recipiente:"), 0, 4 );
        form.add( cmbRecipiente, 1, 4 );
        form.add( criarLabelErro( control.erroRecipienteProperty() ), 2, 4 );

        TextField txtColetor = new TextField();
        txtColetor.textProperty().bindBidirectional( control.coletorProperty() );
        txtColetor.setPrefWidth( 300 );
        form.add( new Label("Coletor responsável:"), 0, 5 );
        form.add( txtColetor, 1, 5 );
        form.add( criarLabelErro( control.erroColetorProperty() ), 2, 5 );

        TextField txtObservacao = new TextField();
        txtObservacao.setPromptText("opcional");
        txtObservacao.textProperty().bindBidirectional( control.observacaoProperty() );
        txtObservacao.setPrefWidth( 300 );
        form.add( new Label("Observação:"), 0, 6 );
        form.add( txtObservacao, 1, 6 );
        form.add( criarLabelErro( control.erroObservacaoProperty() ), 2, 6 );

        Button btnSalvar = new Button("Salvar");
        Button btnLimpar = new Button("Limpar");
        TextField txtBusca = new TextField();
        txtBusca.setPromptText("Pesquisar na tabela");
        form.add( new HBox(8, btnSalvar, btnLimpar, txtBusca), 1, 7 );

        btnSalvar.setOnAction( e -> salvar() );
        btnLimpar.setOnAction( e -> control.limparCampos() );

        TableColumn<Coleta, String> colPonto = new TableColumn<>("Ponto de coleta");
        colPonto.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(nomePonto(item.getValue().getPontoColetaId()))
        );
        TableColumn<Coleta, String> colData = new TableColumn<>("Data");
        colData.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getData().format(Validador.DATA))
        );
        TableColumn<Coleta, String> colVolume = new TableColumn<>("Volume (L)");
        colVolume.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(String.valueOf(item.getValue().getVolumeLitros()))
        );
        TableColumn<Coleta, String> colRecipiente = new TableColumn<>("Tipo de recipiente");
        colRecipiente.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getTipoRecipiente())
        );
        TableColumn<Coleta, String> colColetor = new TableColumn<>("Coletor responsável");
        colColetor.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getColetor())
        );
        TableColumn<Coleta, String> colObservacao = new TableColumn<>("Observação");
        colObservacao.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getObservacao())
        );

        table.getColumns().addAll( colPonto, colData, colVolume, colRecipiente, colColetor, colObservacao );
        table.getColumns().add( criarColunaAcoes() );

        FilteredList<Coleta> filtrada = new FilteredList<>( control.getLista() );
        txtBusca.textProperty().addListener(
            (obs, antigo, novo) -> {
                filtrada.setPredicate( c -> contem( c, novo.trim().toLowerCase() ) );
            }
        );
        table.setItems( filtrada );

        setTop( form );
        setCenter( table );
        recarregar();
    }

    public void recarregar() {
        try {
            control.carregarPontos();
            control.pesquisarTodos();
        } catch (DaoException ex) {
            Mensagens.erro( ex.getMessage() );
        }
    }

    private void salvar() {
        try {
            if (control.salvar()) {
                control.limparCampos();
                Mensagens.info("Registro salvo com sucesso");
            }
        } catch (DaoException ex) {
            Mensagens.erro( ex.getMessage() );
        }
    }

    private void excluir( Coleta c ) {
        if (Mensagens.confirmar("Excluir este registro?")) {
            try {
                control.excluir( c );
            } catch (DaoException ex) {
                Mensagens.erro( ex.getMessage() );
            }
        }
    }

    private Label criarLabelErro( StringProperty erro ) {
        Label lbl = new Label();
        lbl.setStyle("-fx-text-fill: #c62828; -fx-font-size: 11px;");
        lbl.textProperty().bind( erro );
        return lbl;
    }

    private boolean contem( Coleta c, String filtro ) {
        for (TableColumn<Coleta, ?> coluna : table.getColumns()) {
            Object valor = coluna.getCellData( c );
            if (valor != null && valor.toString().toLowerCase().contains( filtro )) {
                return true;
            }
        }
        return filtro.isEmpty();
    }

    private String nomePonto( long id ) {
        PontoColeta p = control.buscarPonto( id );
        return p == null ? String.valueOf(id) : p.toString();
    }

    private TableColumn<Coleta, Void> criarColunaAcoes() {
        TableColumn<Coleta, Void> colAcoes = new TableColumn<>("Ações");
        colAcoes.setCellFactory( tc -> new TableCell<>() {
            private final Button btnEditar = new Button("Editar");
            private final Button btnExcluir = new Button("Excluir");
            private final HBox painelBotoes = new HBox(4, btnEditar, btnExcluir);

            {
                btnEditar.setOnAction( e -> control.editar( getTableRow().getItem() ) );
                btnExcluir.setOnAction( e -> excluir( getTableRow().getItem() ) );
            }

            @Override
            protected void updateItem(Void valor, boolean empty) {
                super.updateItem( valor, empty );
                setGraphic( empty ? null : painelBotoes );
            }
        });
        return colAcoes;
    }
}
