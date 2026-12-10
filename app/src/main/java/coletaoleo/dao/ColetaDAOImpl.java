package coletaoleo.dao;

import coletaoleo.entidade.Coleta;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ColetaDAOImpl implements ColetaDAO {

    @Override
    public void salvar( Coleta c ) {
        String sql = "INSERT INTO coleta (ponto_coleta_id, data, volume_litros, tipo_recipiente, coletor, observacao) "
            + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setLong(1, c.getPontoColetaId());
            stmt.setDate(2, Date.valueOf( c.getData() ));
            stmt.setDouble(3, c.getVolumeLitros());
            stmt.setString(4, c.getTipoRecipiente());
            stmt.setString(5, c.getColetor());
            stmt.setString(6, c.getObservacao());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void atualizar( Coleta c ) {
        String sql = "UPDATE coleta SET ponto_coleta_id=?, data=?, volume_litros=?, tipo_recipiente=?, coletor=?, observacao=? "
            + "WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setLong(1, c.getPontoColetaId());
            stmt.setDate(2, Date.valueOf( c.getData() ));
            stmt.setDouble(3, c.getVolumeLitros());
            stmt.setString(4, c.getTipoRecipiente());
            stmt.setString(5, c.getColetor());
            stmt.setString(6, c.getObservacao());
            stmt.setLong(7, c.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void excluir( long id ) {
        String sql = "DELETE FROM coleta WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public List<Coleta> pesquisarTodos() {
        List<Coleta> lista = new ArrayList<>();
        String sql = "SELECT * FROM coleta ORDER BY data DESC, id DESC";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                lista.add( montar( rs ) );
            }
        } catch (SQLException e) {
            throw new DaoException( e );
        }
        return lista;
    }

    private Coleta montar( ResultSet rs ) throws SQLException {
        Coleta c = new Coleta();
        c.setId( rs.getLong("id") );
        c.setPontoColetaId( rs.getLong("ponto_coleta_id") );
        c.setData( rs.getDate("data").toLocalDate() );
        c.setVolumeLitros( rs.getDouble("volume_litros") );
        c.setTipoRecipiente( rs.getString("tipo_recipiente") );
        c.setColetor( rs.getString("coletor") );
        c.setObservacao( rs.getString("observacao") );
        return c;
    }
}
