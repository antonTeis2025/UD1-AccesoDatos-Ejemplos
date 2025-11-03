package streamsYcsv.storage;

import java.io.IOException;
import java.util.List;

public interface Storage<T> {
    List<T> readAll(String fichero) throws IOException;
    void writeToFile(String fichero, List<T> lista) throws IOException;
}
