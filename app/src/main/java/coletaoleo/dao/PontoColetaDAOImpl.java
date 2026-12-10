package coletaoleo.dao;

import coletaoleo.entidade.PontoColeta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PontoColetaDAOImpl implements PontoColetaDAO {

    @Override
    public void salvar( PontoColeta p ) {
        String sql = "INSERT INTO ponto_coleta (nome, endereco, bairro, responsavel, telefone, capacidade_litros, horario) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getEndereco());
            stmt.setString(3, p.getBairro());
            stmt.setString(4, p.getResponsavel());
            stmt.setString(5, p.getTelefone());
            stmt.setDouble(6, p.getCapacidadeLitros());
            stmt.setString(7, p.getHorario());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void atualizar( PontoColeta p ) {
        String sql = "UPDATE ponto_coleta SET nome=?, endereco=?, bairro=?, responsavel=?, telefone=?, capacidade_litros=?, horario=? "
            + "WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getEndereco());
            stmt.setString(3, p.getBairro());
            stmt.setString(4, p.getResponsavel());
            stmt.setString(5, p.getTelefone());
            stmt.setDouble(6, p.getCapacidadeLitros());
            stmt.setString(7, p.getHorario());
            stmt.setLong(8, p.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void excluir( long id ) {
        String sql = "DELETE FROM ponto_coleta WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public List<PontoColeta> pesquisarTodos() {
        List<PontoColeta> lista = new ArrayList<>();
        String sql = "SELECT * FROM ponto_coleta ORDER BY nome";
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

    private PontoColeta montar( ResultSet rs ) throws SQLException {
        PontoColeta p = new PontoColeta();
        p.setId( rs.getLong("id") );
        p.setNome( rs.getString("nome") );
        p.setEndereco( rs.getString("endereco") );
        p.setBairro( rs.getString("bairro") );
        p.setResponsavel( rs.getString("responsavel") );
        p.setTelefone( rs.getString("telefone") );
        p.setCapacidadeLitros( rs.getDouble("capacidade_litros") );
        p.setHorario( rs.getString("horario") );
        return p;
    }
}
