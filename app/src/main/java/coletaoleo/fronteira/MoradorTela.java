package coletaoleo.fronteira;

import coletaoleo.controle.MoradorControle;
import coletaoleo.dao.DaoException;
import coletaoleo.entidade.Morador;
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

public class MoradorTela extends BorderPane {

    private MoradorControle control = new MoradorControle();
    private TableView<Morador> table = new TableView<>();

    public MoradorTela() {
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

        TextField txtNome = new TextField();
        txtNome.textProperty().bindBidirectional( control.nomeProperty() );
        txtNome.setPrefWidth( 300 );
        form.add( new Label("Nome:"), 0, 1 );
        form.add( txtNome, 1, 1 );
        form.add( criarLabelErro( control.erroNomeProperty() ), 2, 1 );

        TextField txtCpf = new TextField();
        txtCpf.setPromptText("000.000.000-00");
        txtCpf.textProperty().bindBidirectional( control.cpfProperty() );
        txtCpf.setPrefWidth( 300 );
        form.add( new Label("CPF:"), 0, 2 );
        form.add( txtCpf, 1, 2 );
        form.add( criarLabelErro( control.erroCpfProperty() ), 2, 2 );

        TextField txtTelefone = new TextField();
        txtTelefone.setPromptText("(11) 91234-5678");
        txtTelefone.textProperty().bindBidirectional( control.telefoneProperty() );
        txtTelefone.setPrefWidth( 300 );
        form.add( new Label("Telefone:"), 0, 3 );
        form.add( txtTelefone, 1, 3 );
        form.add( criarLabelErro( control.erroTelefoneProperty() ), 2, 3 );

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("opcional");
        txtEmail.textProperty().bindBidirectional( control.emailProperty() );
        txtEmail.setPrefWidth( 300 );
        form.add( new Label("Email:"), 0, 4 );
        form.add( txtEmail, 1, 4 );
        form.add( criarLabelErro( control.erroEmailProperty() ), 2, 4 );

        TextField txtEndereco = new TextField();
        txtEndereco.textProperty().bindBidirectional( control.enderecoProperty() );
        txtEndereco.setPrefWidth( 300 );
        form.add( new Label("Endereço:"), 0, 5 );
        form.add( txtEndereco, 1, 5 );
        form.add( criarLabelErro( control.erroEnderecoProperty() ), 2, 5 );

        ComboBox<PontoColeta> cmbPonto = new ComboBox<>();
        cmbPonto.setItems( control.getPontos() );
        cmbPonto.valueProperty().bindBidirectional( control.pontoProperty() );
        cmbPonto.setPrefWidth( 300 );
        form.add( new Label("Ponto de coleta:"), 0, 6 );
        form.add( cmbPonto, 1, 6 );
        form.add( criarLabelErro( control.erroPontoProperty() ), 2, 6 );

        Button btnSalvar = new Button("Salvar");
        Button btnLimpar = new Button("Limpar");
        TextField txtBusca = new TextField();
        txtBusca.setPromptText("Pesquisar na tabela");
        form.add( new HBox(8, btnSalvar, btnLimpar, txtBusca), 1, 7 );

        btnSalvar.setOnAction( e -> salvar() );
        btnLimpar.setOnAction( e -> control.limparCampos() );

        TableColumn<Morador, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getNome())
        );
        TableColumn<Morador, String> colCpf = new TableColumn<>("CPF");
        colCpf.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getCpf())
        );
        TableColumn<Morador, String> colTelefone = new TableColumn<>("Telefone");
        colTelefone.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getTelefone())
        );
        TableColumn<Morador, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getEmail())
        );
        TableColumn<Morador, String> colEndereco = new TableColumn<>("Endereço");
        colEndereco.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getEndereco())
        );
        TableColumn<Morador, String> colPonto = new TableColumn<>("Ponto de coleta");
        colPonto.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(nomePonto(item.getValue().getPontoColetaId()))
        );

        table.getColumns().addAll( colNome, colCpf, colTelefone, colEmail, colEndereco, colPonto );
        table.getColumns().add( criarColunaAcoes() );

        FilteredList<Morador> filtrada = new FilteredList<>( control.getLista() );
        txtBusca.textProperty().addListener(
            (obs, antigo, novo) -> {
                filtrada.setPredicate( m -> contem( m, novo.trim().toLowerCase() ) );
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

    private void excluir( Morador m ) {
        if (Mensagens.confirmar("Excluir este registro?")) {
            try {
                control.excluir( m );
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

    private boolean contem( Morador m, String filtro ) {
        for (TableColumn<Morador, ?> coluna : table.getColumns()) {
            Object valor = coluna.getCellData( m );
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

    private TableColumn<Morador, Void> criarColunaAcoes() {
        TableColumn<Morador, Void> colAcoes = new TableColumn<>("Ações");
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
