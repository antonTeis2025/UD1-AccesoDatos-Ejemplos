package jsonYapi.repository;

import java.util.List;

public interface Repository<T, ID> {
    List<T> getAll();
    T getByName(ID id);
    ID create(T entity);
    T update(ID id, T entity);
    T delete(ID id);
}
