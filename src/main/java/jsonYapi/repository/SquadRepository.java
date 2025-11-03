package jsonYapi.repository;

import jsonYapi.api.ApiCient;
import jsonYapi.models.Squad;
import jsonYapi.models.Superhero;
import jsonYapi.storage.SquadStorage;

import java.io.IOException;
import java.util.List;

public class SquadRepository implements Repository<Squad, String>{
    private final List<Squad> squadList;
    private final SquadStorage sq;
    private final ApiCient apiCient;

    public SquadRepository(SquadStorage sq) throws IOException, InterruptedException {
        this.sq = sq;
        apiCient = new ApiCient();
        // Obtiene la lista desde un fichero
        // con el package Storage

        // squadList = sq.getAll("C:\\Users\\clase\\Documents\\Practicas_AD_Tema_1\\src\\main\\java\\json\\superheroes.json");

        // Obtiene la lista desde la API
        squadList = apiCient.getAll("http://127.0.0.1:8000/squads");
    }

    @Override
    public List<Squad> getAll() {
        return squadList;
    }

    @Override
    public Squad getByName(String s) {
        return squadList.stream().
                filter(squad -> squad.getSquadName().equals(s)).toList().get(0);
    }

    @Override
    public String create(Squad entity) {
        squadList.add(entity);
        return entity.getSquadName();
    }

    @Override
    public Squad update(String s, Squad entity) {
        Squad squad = getByName(s);
        squadList.remove(squad);
        squadList.add(entity);
        return entity;
    }

    @Override
    public Squad delete(String s) {
        Squad squad = getByName(s);
        squadList.remove(squad);
        return squad;
    }

    public Superhero addSuperhero(String squad_name, Superhero s) {
        List<Superhero> members = getByName(squad_name).getMembers();
        members.add(s);
        getByName(squad_name).setMembers(members);
        return s;
    }

    public void printAll() {
        getAll().stream().forEach(System.out::println);
    }
    public void printAllformated() {
        getAll().stream()
                .forEach(
                        squad -> {
                            System.out.println(String.format("---- %s ----" +
                                            "\n%s\n%s",
                                    squad.getSquadName(),
                                    squad.getHome_town(),
                                    squad.getSecretBase()));
                        }
                );
    }

    public void save(String file) throws IOException {
        sq.writeAll(file,
                getAll());
    }
}
