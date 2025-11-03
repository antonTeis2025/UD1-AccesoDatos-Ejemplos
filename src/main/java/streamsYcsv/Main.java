package streamsYcsv;

import streamsYcsv.models.Accidente;
import streamsYcsv.repository.AccidenteRepository;
import streamsYcsv.storage.AccidenteStorage;

import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) throws IOException {
        AccidenteStorage accidenteStorage = new AccidenteStorage();

        AccidenteRepository accidenteRepository = new AccidenteRepository(accidenteStorage);

        // accidenteRepository.findById(16).stream().forEach(System.out::println);

        // accidenteRepository.findByExpediente("2025S000056").stream().forEach(System.out::println);

        List<Accidente> accidentes = accidenteRepository.findAll();

        System.out.println("-------- Accidentes agrupados por sexo --------");
        accidentes.stream()
                .collect(Collectors.groupingBy(Accidente::getSexo))
                .forEach((sexo, lista) -> {
                    System.out.println(sexo + ": " + lista.size() + " accidentes");

                });

        System.out.println("-------- Accidentes con tiempo nublado --------");
        long accidentesNublados = accidentes.stream()
                .filter(accidente -> accidente.getEstado_meteorologico().equals("Nublado"))
                .count();
        System.out.println("Ha habido " + accidentesNublados);

        System.out.println("-------- Lista de accidentes de mujeres ordenados por numero descendiente --------");
        accidentes.stream()
                .filter(accidente -> accidente.getSexo().equals("Mujer"))
                .sorted(Comparator.comparing(Accidente::getNumero).reversed())
                .forEach(System.out::println);
    }
}
