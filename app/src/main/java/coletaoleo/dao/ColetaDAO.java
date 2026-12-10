package coletaoleo.dao;

import coletaoleo.entidade.Coleta;
import java.util.List;

public interface ColetaDAO {
    void salvar( Coleta c );
    void atualizar( Coleta c );
    void excluir( long id );
    List<Coleta> pesquisarTodos();
}
