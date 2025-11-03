package streamsYcsv.storage;

import streamsYcsv.models.Accidente;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class AccidenteStorage implements Storage<Accidente> {


    @Override
    public List<Accidente> readAll(String fichero) throws IOException {
        List<Accidente> lista = new ArrayList<Accidente>();

        Path ficheroPath = Path.of(fichero);

        if (!Files.exists(ficheroPath)) {
            throw new RuntimeException("[!] No existe el fichero " + fichero);
        }

        Files.readAllLines(ficheroPath).stream().skip(1).forEach(
                linea -> {
                    // por cada linea parsearla a objeto Accidente
                    Accidente a = parser(linea);
                    if (a!=null) {
                        lista.add(a);
                    }
                }
        );

        return lista;
    }

    @Override
    public void writeToFile(String fichero, List<Accidente> lista) throws IOException {
        if (!Files.exists(Path.of(fichero))) {
            Files.createFile(Path.of(fichero));
        }
        // escribe la cabecera
        Files.writeString(Path.of(fichero), "num_expediente;fecha;hora;localizacion;numero;distrito;tipo_accidente;estado_meteorologico;tipo_vehiculo;tipo_persona;sexo");

        lista.stream().forEach(
                objeto -> {
                    try {
                        Files.writeString(Path.of(fichero),
                                String.format("\n%s;%s;%s;%s;%d;%s;%s;%s;%s;%s;%s",
                                        objeto.getNum_expediente(),
                                        objeto.getFecha(),
                                        objeto.getHora(),
                                        objeto.getLocalizacion(),
                                        objeto.getNumero(),
                                        objeto.getDistrito(),
                                        objeto.getTipo_accidente(),
                                        objeto.getEstado_meteorologico(),
                                        objeto.getTipo_vehiculo(),
                                        objeto.getTipo_persona(),
                                        objeto.getSexo()
                                ),
                                StandardOpenOption.APPEND);
                        System.out.println("[+] Escrito " + objeto.toString());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
        );
    }

    private Accidente parser(String linea) {
        String[] campo = linea.split(";");
        // comprobamos que el numero sea un numero realmente
        try {
            Integer.parseInt(campo[4]);
        } catch (NumberFormatException e) {
            // si no lo es devolvemos nulo
            return null;

        }

        return new Accidente(
                campo[0], // exp
                campo[1], // fecha
                campo[2], // hora
                campo[3], // localiz
                Integer.parseInt(campo[4]), // numero
                campo[6], // distrito
                campo[7], // tipo accidente
                campo[8], // estado mete
                campo[9], // tipo_vehi
                campo[10], // tipo_pers
                campo[12] // serso
        );
    }
}
