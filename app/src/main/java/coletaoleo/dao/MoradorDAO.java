package coletaoleo.dao;

import coletaoleo.entidade.Morador;
import java.util.List;

public interface MoradorDAO {
    void salvar( Morador m );
    void atualizar( Morador m );
    void excluir( long id );
    List<Morador> pesquisarTodos();
}
