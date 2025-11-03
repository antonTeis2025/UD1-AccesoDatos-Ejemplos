package jsonYapi;

import jsonYapi.models.Squad;
import jsonYapi.models.Superhero;
import jsonYapi.repository.SquadRepository;
import jsonYapi.storage.SquadStorage;

import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        SquadStorage ss = new SquadStorage();
        SquadRepository sq = new SquadRepository(ss);
        System.out.println("\nAntes de añadir nada:");
        sq.printAllformated();

        Superhero s1 = new Superhero();
        s1.setName("Super pepe");
        s1.setAge(69);
        s1.setSecretIdentity("Pepe");
        s1.setPowers(List.of("SuperMierda", "SuperCagada"));

        Squad newSquad = new Squad();
        newSquad.setSquadName("Supercagaos");
        newSquad.setHome_town("Cangas");
        newSquad.setFormed(2018);
        newSquad.setSecretBase("A casa do pirolas (moaña)");
        newSquad.setActive(true);
        newSquad.setMembers(List.of(s1));

        sq.create(newSquad);
        System.out.println("\nCrear nueva squad:");
        sq.printAll();

        // System.out.println("\nBorra squad:");

        // sq.delete("Super hero squad");
        // sq.printAllformated();
        System.out.println("\nGuardando todo a results.json...");
        sq.save("C:\\Users\\clase\\Documents\\Practicas_AD_Tema_1\\src\\main\\java\\json\\results.json");

    }
}
