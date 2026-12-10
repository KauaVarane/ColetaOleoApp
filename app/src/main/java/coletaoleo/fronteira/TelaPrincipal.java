package coletaoleo.fronteira;

import coletaoleo.seguranca.Sessao;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

public class TelaPrincipal extends BorderPane {

    private final TabPane abas = new TabPane();

    public TelaPrincipal(Runnable aoSair) {
        Label lblUsuario = new Label(String.format("Usuário: %s (%s)",
                Sessao.getUsuario().getLogin(), Sessao.getUsuario().getPerfil().getDescricao()));
        Region espaco = new Region();
        HBox.setHgrow(espaco, Priority.ALWAYS);
        Button btnSair = new Button("Sair");
        btnSair.setOnAction(e -> {
            Sessao.encerrar();
            aoSair.run();
        });
        HBox topo = new HBox(8, lblUsuario, espaco, btnSair);
        topo.setPadding(new Insets(8));

        boolean admin = Sessao.admin();

        PontoColetaTela pontos = new PontoColetaTela( admin );
        criarAba("Pontos de Coleta", pontos, pontos::recarregar);

        MoradorTela moradores = new MoradorTela();
        criarAba("Moradores", moradores, moradores::recarregar);

        ColetaTela coletas = new ColetaTela();
        criarAba("Coletas", coletas, coletas::recarregar);

        if (admin) {
            UsuarioTela usuarios = new UsuarioTela();
            criarAba("Usuários", usuarios, usuarios::recarregar);
        }

        setTop(topo);
        setCenter(abas);
    }

    private void criarAba(String titulo, Node tela, Runnable recarregar) {
        Tab aba = new Tab(titulo, tela);
        aba.setClosable(false);
        aba.setOnSelectionChanged(e -> {
            if (aba.isSelected()) {
                recarregar.run();
            }
        });
        abas.getTabs().add(aba);
    }
}
