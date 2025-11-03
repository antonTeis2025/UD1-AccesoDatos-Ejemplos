package jsonYapi.storage;

import java.io.IOException;
import java.util.List;

public interface Storage<T> {
    List<T> getAll(String fichero) throws IOException;
    List<T> writeAll(String fichero, List<T> lista) throws IOException;
}
