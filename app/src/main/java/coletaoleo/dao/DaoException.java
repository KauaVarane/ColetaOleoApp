package coletaoleo.dao;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class DaoException extends RuntimeException {
    public DaoException(SQLException e) {
        super(e instanceof SQLIntegrityConstraintViolationException
                ? "Operação não permitida: o registro está vinculado a outros ou já existe."
                : "Erro ao acessar o banco de dados: " + e.getMessage(), e);
    }
}
