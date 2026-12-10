package coletaoleo.dao;

import coletaoleo.entidade.PontoColeta;
import java.util.List;

public interface PontoColetaDAO {
    void salvar( PontoColeta p );
    void atualizar( PontoColeta p );
    void excluir( long id );
    List<PontoColeta> pesquisarTodos();
}
