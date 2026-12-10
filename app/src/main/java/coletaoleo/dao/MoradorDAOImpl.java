package coletaoleo.dao;

import coletaoleo.entidade.Morador;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MoradorDAOImpl implements MoradorDAO {

    @Override
    public void salvar( Morador m ) {
        String sql = "INSERT INTO morador (nome, cpf, telefone, email, endereco, ponto_coleta_id) "
            + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getCpf());
            stmt.setString(3, m.getTelefone());
            stmt.setString(4, m.getEmail());
            stmt.setString(5, m.getEndereco());
            stmt.setLong(6, m.getPontoColetaId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void atualizar( Morador m ) {
        String sql = "UPDATE morador SET nome=?, cpf=?, telefone=?, email=?, endereco=?, ponto_coleta_id=? "
            + "WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setString(1, m.getNome());
            stmt.setString(2, m.getCpf());
            stmt.setString(3, m.getTelefone());
            stmt.setString(4, m.getEmail());
            stmt.setString(5, m.getEndereco());
            stmt.setLong(6, m.getPontoColetaId());
            stmt.setLong(7, m.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void excluir( long id ) {
        String sql = "DELETE FROM morador WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public List<Morador> pesquisarTodos() {
        List<Morador> lista = new ArrayList<>();
        String sql = "SELECT * FROM morador ORDER BY nome";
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

    private Morador montar( ResultSet rs ) throws SQLException {
        Morador m = new Morador();
        m.setId( rs.getLong("id") );
        m.setNome( rs.getString("nome") );
        m.setCpf( rs.getString("cpf") );
        m.setTelefone( rs.getString("telefone") );
        m.setEmail( rs.getString("email") );
        m.setEndereco( rs.getString("endereco") );
        m.setPontoColetaId( rs.getLong("ponto_coleta_id") );
        return m;
    }
}
