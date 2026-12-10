package coletaoleo;

import coletaoleo.fronteira.LoginTela;
import coletaoleo.fronteira.TelaPrincipal;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    private Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Coleta de Óleo");
        mostrarLogin();
        stage.show();
    }

    private void mostrarLogin() {
        stage.setScene(new Scene(new LoginTela(this::mostrarPrincipal), 400, 300));
    }

    private void mostrarPrincipal() {
        stage.setScene(new Scene(new TelaPrincipal(this::mostrarLogin), 1100, 650));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
