package coletaoleo.fronteira;

import coletaoleo.controle.PontoColetaControle;
import coletaoleo.dao.DaoException;
import coletaoleo.entidade.PontoColeta;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.StringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class PontoColetaTela extends BorderPane {

    private PontoColetaControle control = new PontoColetaControle();
    private TableView<PontoColeta> table = new TableView<>();

    public PontoColetaTela(boolean podeAlterar) {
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

        TextField txtEndereco = new TextField();
        txtEndereco.textProperty().bindBidirectional( control.enderecoProperty() );
        txtEndereco.setPrefWidth( 300 );
        form.add( new Label("Endereço:"), 0, 2 );
        form.add( txtEndereco, 1, 2 );
        form.add( criarLabelErro( control.erroEnderecoProperty() ), 2, 2 );

        TextField txtBairro = new TextField();
        txtBairro.textProperty().bindBidirectional( control.bairroProperty() );
        txtBairro.setPrefWidth( 300 );
        form.add( new Label("Bairro:"), 0, 3 );
        form.add( txtBairro, 1, 3 );
        form.add( criarLabelErro( control.erroBairroProperty() ), 2, 3 );

        TextField txtResponsavel = new TextField();
        txtResponsavel.textProperty().bindBidirectional( control.responsavelProperty() );
        txtResponsavel.setPrefWidth( 300 );
        form.add( new Label("Responsável:"), 0, 4 );
        form.add( txtResponsavel, 1, 4 );
        form.add( criarLabelErro( control.erroResponsavelProperty() ), 2, 4 );

        TextField txtTelefone = new TextField();
        txtTelefone.setPromptText("(11) 91234-5678");
        txtTelefone.textProperty().bindBidirectional( control.telefoneProperty() );
        txtTelefone.setPrefWidth( 300 );
        form.add( new Label("Telefone:"), 0, 5 );
        form.add( txtTelefone, 1, 5 );
        form.add( criarLabelErro( control.erroTelefoneProperty() ), 2, 5 );

        TextField txtCapacidade = new TextField();
        txtCapacidade.setPromptText("litros");
        txtCapacidade.textProperty().bindBidirectional( control.capacidadeProperty() );
        txtCapacidade.setPrefWidth( 300 );
        form.add( new Label("Capacidade (L):"), 0, 6 );
        form.add( txtCapacidade, 1, 6 );
        form.add( criarLabelErro( control.erroCapacidadeProperty() ), 2, 6 );

        TextField txtHorario = new TextField();
        txtHorario.setPromptText("08:00 - 18:00");
        txtHorario.textProperty().bindBidirectional( control.horarioProperty() );
        txtHorario.setPrefWidth( 300 );
        form.add( new Label("Horário:"), 0, 7 );
        form.add( txtHorario, 1, 7 );
        form.add( criarLabelErro( control.erroHorarioProperty() ), 2, 7 );

        Button btnSalvar = new Button("Salvar");
        Button btnLimpar = new Button("Limpar");
        TextField txtBusca = new TextField();
        txtBusca.setPromptText("Pesquisar na tabela");
        form.add( new HBox(8, btnSalvar, btnLimpar, txtBusca), 1, 8 );
        btnSalvar.setDisable( !podeAlterar );
        if (!podeAlterar) {
            form.add( new Label("Seu perfil permite apenas consultar."), 1, 9 );
        }

        btnSalvar.setOnAction( e -> salvar() );
        btnLimpar.setOnAction( e -> control.limparCampos() );

        TableColumn<PontoColeta, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getNome())
        );
        TableColumn<PontoColeta, String> colEndereco = new TableColumn<>("Endereço");
        colEndereco.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getEndereco())
        );
        TableColumn<PontoColeta, String> colBairro = new TableColumn<>("Bairro");
        colBairro.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getBairro())
        );
        TableColumn<PontoColeta, String> colResponsavel = new TableColumn<>("Responsável");
        colResponsavel.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getResponsavel())
        );
        TableColumn<PontoColeta, String> colTelefone = new TableColumn<>("Telefone");
        colTelefone.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getTelefone())
        );
        TableColumn<PontoColeta, String> colCapacidade = new TableColumn<>("Capacidade (L)");
        colCapacidade.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(String.valueOf(item.getValue().getCapacidadeLitros()))
        );
        TableColumn<PontoColeta, String> colHorario = new TableColumn<>("Horário");
        colHorario.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getHorario())
        );

        table.getColumns().addAll( colNome, colEndereco, colBairro, colResponsavel, colTelefone, colCapacidade, colHorario );
        if (podeAlterar) {
            table.getColumns().add( criarColunaAcoes() );
        }

        FilteredList<PontoColeta> filtrada = new FilteredList<>( control.getLista() );
        txtBusca.textProperty().addListener(
            (obs, antigo, novo) -> {
                filtrada.setPredicate( p -> contem( p, novo.trim().toLowerCase() ) );
            }
        );
        table.setItems( filtrada );

        setTop( form );
        setCenter( table );
        recarregar();
    }

    public void recarregar() {
        try {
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

    private void excluir( PontoColeta p ) {
        if (Mensagens.confirmar("Excluir este registro?")) {
            try {
                control.excluir( p );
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

    private boolean contem( PontoColeta p, String filtro ) {
        for (TableColumn<PontoColeta, ?> coluna : table.getColumns()) {
            Object valor = coluna.getCellData( p );
            if (valor != null && valor.toString().toLowerCase().contains( filtro )) {
                return true;
            }
        }
        return filtro.isEmpty();
    }

    private TableColumn<PontoColeta, Void> criarColunaAcoes() {
        TableColumn<PontoColeta, Void> colAcoes = new TableColumn<>("Ações");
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
