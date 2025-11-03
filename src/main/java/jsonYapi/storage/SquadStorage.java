package jsonYapi.storage;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.SerializationFeature;
import jsonYapi.models.Squad;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SquadStorage implements Storage<Squad>{
    @Override
    public List<Squad> getAll(String fichero) throws IOException {

        Path rutaF = Path.of(fichero);

        if (!Files.exists(rutaF)) {
            throw new RuntimeException("No existe el fichero");
        }

        ObjectMapper om = new ObjectMapper();
        List<Squad> sqadList = om.readValue(
                Files.readAllBytes(rutaF),
                new TypeReference<List<Squad>>() {}
        );

        return sqadList;
    }


    @Override
    public List<Squad> writeAll(String fichero, List<Squad> lista) throws IOException {
        ObjectMapper om = new ObjectMapper();
        // esto es pa que quede rexulon
        // el formato y no eche to en una sola linea
        om.enable(SerializationFeature.INDENT_OUTPUT);
        om.writeValue(new File(fichero), lista);
        return List.of();
    }
}
