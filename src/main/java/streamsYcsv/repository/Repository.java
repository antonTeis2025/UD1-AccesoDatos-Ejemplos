package streamsYcsv.repository;

import java.util.List;

// CRUD
public interface Repository<T> {
    T create(T entity);
    List<T> findById(int id);
    List<T> findAll();
    T update(int id, T entity);
    T delete(int id);
}
