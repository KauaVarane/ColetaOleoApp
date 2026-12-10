package coletaoleo.fronteira;

import coletaoleo.controle.UsuarioControle;
import coletaoleo.dao.DaoException;
import coletaoleo.entidade.Usuario;
import coletaoleo.seguranca.Perfil;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.beans.property.StringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class UsuarioTela extends BorderPane {

    private UsuarioControle control = new UsuarioControle();
    private TableView<Usuario> table = new TableView<>();

    public UsuarioTela() {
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

        TextField txtLogin = new TextField();
        txtLogin.textProperty().bindBidirectional( control.loginProperty() );
        txtLogin.setPrefWidth( 300 );
        form.add( new Label("Login:"), 0, 1 );
        form.add( txtLogin, 1, 1 );
        form.add( criarLabelErro( control.erroLoginProperty() ), 2, 1 );

        PasswordField txtSenha = new PasswordField();
        txtSenha.setPromptText("em branco = manter a atual");
        txtSenha.textProperty().bindBidirectional( control.senhaProperty() );
        txtSenha.setPrefWidth( 300 );
        form.add( new Label("Senha:"), 0, 2 );
        form.add( txtSenha, 1, 2 );
        form.add( criarLabelErro( control.erroSenhaProperty() ), 2, 2 );

        ComboBox<Perfil> cmbPerfil = new ComboBox<>();
        cmbPerfil.getItems().addAll( Perfil.values() );
        cmbPerfil.valueProperty().bindBidirectional( control.perfilProperty() );
        cmbPerfil.setPrefWidth( 300 );
        form.add( new Label("Perfil:"), 0, 3 );
        form.add( cmbPerfil, 1, 3 );
        form.add( criarLabelErro( control.erroPerfilProperty() ), 2, 3 );

        TextField txtNome = new TextField();
        txtNome.textProperty().bindBidirectional( control.nomeProperty() );
        txtNome.setPrefWidth( 300 );
        form.add( new Label("Nome:"), 0, 4 );
        form.add( txtNome, 1, 4 );
        form.add( criarLabelErro( control.erroNomeProperty() ), 2, 4 );

        TextField txtEmail = new TextField();
        txtEmail.setPromptText("opcional");
        txtEmail.textProperty().bindBidirectional( control.emailProperty() );
        txtEmail.setPrefWidth( 300 );
        form.add( new Label("Email:"), 0, 5 );
        form.add( txtEmail, 1, 5 );
        form.add( criarLabelErro( control.erroEmailProperty() ), 2, 5 );

        ComboBox<String> cmbAtivo = new ComboBox<>();
        cmbAtivo.getItems().addAll("Sim", "Não");
        cmbAtivo.valueProperty().bindBidirectional( control.ativoProperty() );
        cmbAtivo.setPrefWidth( 300 );
        form.add( new Label("Ativo:"), 0, 6 );
        form.add( cmbAtivo, 1, 6 );
        form.add( criarLabelErro( control.erroAtivoProperty() ), 2, 6 );

        Button btnSalvar = new Button("Salvar");
        Button btnLimpar = new Button("Limpar");
        TextField txtBusca = new TextField();
        txtBusca.setPromptText("Pesquisar na tabela");
        form.add( new HBox(8, btnSalvar, btnLimpar, txtBusca), 1, 7 );

        btnSalvar.setOnAction( e -> salvar() );
        btnLimpar.setOnAction( e -> control.limparCampos() );

        TableColumn<Usuario, String> colLogin = new TableColumn<>("Login");
        colLogin.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getLogin())
        );
        TableColumn<Usuario, String> colPerfil = new TableColumn<>("Perfil");
        colPerfil.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getPerfil().getDescricao())
        );
        TableColumn<Usuario, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getNome())
        );
        TableColumn<Usuario, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().getEmail())
        );
        TableColumn<Usuario, String> colAtivo = new TableColumn<>("Ativo");
        colAtivo.setCellValueFactory(
            item -> new ReadOnlyStringWrapper(item.getValue().isAtivo() ? "Sim" : "Não")
        );

        table.getColumns().addAll( colLogin, colPerfil, colNome, colEmail, colAtivo );
        table.getColumns().add( criarColunaAcoes() );

        FilteredList<Usuario> filtrada = new FilteredList<>( control.getLista() );
        txtBusca.textProperty().addListener(
            (obs, antigo, novo) -> {
                filtrada.setPredicate( u -> contem( u, novo.trim().toLowerCase() ) );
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

    private void excluir( Usuario u ) {
        if (Mensagens.confirmar("Excluir este registro?")) {
            try {
                String motivo = control.excluir( u );
                if (motivo != null) {
                    Mensagens.erro( motivo );
                }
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

    private boolean contem( Usuario u, String filtro ) {
        for (TableColumn<Usuario, ?> coluna : table.getColumns()) {
            Object valor = coluna.getCellData( u );
            if (valor != null && valor.toString().toLowerCase().contains( filtro )) {
                return true;
            }
        }
        return filtro.isEmpty();
    }

    private TableColumn<Usuario, Void> criarColunaAcoes() {
        TableColumn<Usuario, Void> colAcoes = new TableColumn<>("Ações");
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
