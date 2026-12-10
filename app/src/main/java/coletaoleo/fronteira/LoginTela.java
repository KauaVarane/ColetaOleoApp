package coletaoleo.fronteira;

import coletaoleo.controle.LoginControle;
import coletaoleo.dao.DaoException;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class LoginTela extends VBox {

    private LoginControle control = new LoginControle();

    public LoginTela(Runnable aoEntrar) {
        setAlignment( Pos.CENTER );
        setSpacing( 12 );
        setPadding( new Insets(24) );

        Label titulo = new Label("Coleta de Óleo - Login");
        titulo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        TextField txtLogin = new TextField();
        txtLogin.setPromptText("usuário");
        PasswordField txtSenha = new PasswordField();
        txtSenha.setPromptText("senha");

        GridPane form = new GridPane();
        form.setHgap( 8 );
        form.setVgap( 8 );
        form.setAlignment( Pos.CENTER );
        form.add( new Label("Usuário:"), 0, 0 );
        form.add( txtLogin, 1, 0 );
        form.add( new Label("Senha:"), 0, 1 );
        form.add( txtSenha, 1, 1 );

        Label lblErro = new Label();
        lblErro.setStyle("-fx-text-fill: #c62828;");

        txtLogin.textProperty().bindBidirectional( control.loginProperty() );
        txtSenha.textProperty().bindBidirectional( control.senhaProperty() );
        lblErro.textProperty().bind( control.erroProperty() );

        Button btnEntrar = new Button("Entrar");
        btnEntrar.setDefaultButton( true );
        btnEntrar.setOnAction( e -> {
            try {
                if (control.entrar()) {
                    aoEntrar.run();
                }
            } catch (DaoException ex) {
                control.erroProperty().set("Não foi possível conectar ao banco de dados");
            }
        });

        getChildren().addAll( titulo, form, btnEntrar, lblErro );
    }
}
