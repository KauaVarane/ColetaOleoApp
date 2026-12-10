package coletaoleo.fronteira;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

public class Mensagens {

    private Mensagens() {
    }

    public static void info(String texto) {
        new Alert(AlertType.INFORMATION, texto, ButtonType.OK).showAndWait();
    }

    public static void erro(String texto) {
        new Alert(AlertType.ERROR, texto, ButtonType.OK).showAndWait();
    }

    public static boolean confirmar(String texto) {
        return new Alert(AlertType.CONFIRMATION, texto, ButtonType.YES, ButtonType.NO)
                .showAndWait().filter(b -> b == ButtonType.YES).isPresent();
    }
}
