package coletaoleo.dao;

import coletaoleo.entidade.Usuario;
import java.util.List;

public interface UsuarioDAO {
    void salvar( Usuario u );
    void atualizar( Usuario u );
    void excluir( long id );
    List<Usuario> pesquisarTodos();
    Usuario porLogin( String login );
}
