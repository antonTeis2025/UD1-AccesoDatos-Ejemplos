package streamsYcsv.repository;

import streamsYcsv.models.Accidente;
import streamsYcsv.storage.AccidenteStorage;

import java.io.IOException;
import java.util.List;

public class AccidenteRepository implements Repository<Accidente> {
    private final AccidenteStorage storage;
    private final List<Accidente> accidentes;
    public AccidenteRepository(AccidenteStorage storage) throws IOException {
        this.storage = storage;
        accidentes = storage.readAll("C:\\Users\\clase\\Documents\\Practicas_AD_Tema_1\\src\\main\\java\\streams\\2025_Accidentalidad.csv");
    }

    @Override
    public Accidente create(Accidente entity) {
        accidentes.add(entity);
        return entity;
    }

    @Override
    public List<Accidente> findById(int id) {
        return accidentes.stream().filter(accidente ->
            accidente.getNumero() == id
        ).toList();
    }

    public List<Accidente> findByExpediente(String n_exp) {
        return accidentes.stream().filter(accidente ->
                accidente.getNum_expediente().equals(n_exp)
        ).toList();
    }

    @Override
    public List<Accidente> findAll() {
        return accidentes;
    }

    @Override
    public Accidente update(int id, Accidente entity) {
        return null;
    }

    @Override
    public Accidente delete(int id) {
        return null;
    }
}
