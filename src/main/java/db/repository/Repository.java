package db.repository;

import java.sql.SQLException;
import java.util.List;

public interface Repository<T, ID> {
    T create(T entity) throws SQLException;
    ID createAndGetId(T entity) throws SQLException;
    List<T> getAll() throws SQLException;
    T getById(ID id) throws SQLException;
    T update(ID id, T entity) throws SQLException;
    T delete(ID id) throws SQLException;
}
