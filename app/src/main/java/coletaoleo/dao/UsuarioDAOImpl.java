package coletaoleo.dao;

import coletaoleo.entidade.Usuario;
import coletaoleo.seguranca.Perfil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImpl implements UsuarioDAO {

    @Override
    public void salvar( Usuario u ) {
        String sql = "INSERT INTO usuario (login, senha_hash, perfil, nome, email, ativo) "
            + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setString(1, u.getLogin());
            stmt.setString(2, u.getSenhaHash());
            stmt.setString(3, u.getPerfil().name());
            stmt.setString(4, u.getNome());
            stmt.setString(5, u.getEmail());
            stmt.setBoolean(6, u.isAtivo());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void atualizar( Usuario u ) {
        String sql = "UPDATE usuario SET login=?, senha_hash=?, perfil=?, nome=?, email=?, ativo=? "
            + "WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setString(1, u.getLogin());
            stmt.setString(2, u.getSenhaHash());
            stmt.setString(3, u.getPerfil().name());
            stmt.setString(4, u.getNome());
            stmt.setString(5, u.getEmail());
            stmt.setBoolean(6, u.isAtivo());
            stmt.setLong(7, u.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public void excluir( long id ) {
        String sql = "DELETE FROM usuario WHERE id=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException( e );
        }
    }

    @Override
    public List<Usuario> pesquisarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario ORDER BY nome";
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

    @Override
    public Usuario porLogin( String login ) {
        Usuario u = null;
        String sql = "SELECT * FROM usuario WHERE login=?";
        try (Connection con = Conexao.getConexao();
                PreparedStatement stmt = con.prepareStatement( sql )) {
            stmt.setString(1, login);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                u = montar( rs );
            }
        } catch (SQLException e) {
            throw new DaoException( e );
        }
        return u;
    }

    private Usuario montar( ResultSet rs ) throws SQLException {
        Usuario u = new Usuario();
        u.setId( rs.getLong("id") );
        u.setLogin( rs.getString("login") );
        u.setSenhaHash( rs.getString("senha_hash") );
        u.setPerfil( Perfil.valueOf( rs.getString("perfil") ) );
        u.setNome( rs.getString("nome") );
        u.setEmail( rs.getString("email") );
        u.setAtivo( rs.getBoolean("ativo") );
        return u;
    }
}
