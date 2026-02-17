package service;
import model.Astronaut;
import model.AstronautStatus;
import repository.AstronautRepo;
import java.nio.file.Path;
import java.util.List;
public class AstronautService {
    // Repository-ul pentru accesul la date
    private final AstronautRepo astronautRepo;

     ///Constructor - inițializează repository-ul cu calea către JSON

    public AstronautService() {
        this.astronautRepo = new AstronautRepo(Path.of("data/astronauts.json"));
    }

     ///EXERCIȚIU 1 - Afișează numărul de astronauti încărcați

    public void printAstronautsCount() {
        long count = astronautRepo.count();
        System.out.printf("Drivers loaded: %d%n", count);
    }
/// Returnează lista tuturor astronautilor

    public List<String> printAllAstronauts() {

        List<Astronaut> astronauts = astronautRepo.findAll();

        return astronauts.stream()
                .map(f -> String.format("[#%d] %s | %s | %s | exp=%s",
                        f.getId(),
                        f.getName(),
                        f.getSpacecraft(),
                        f.getStatus(),
                        f.getExperienceLevel()))
                .toList();
    }

    /// EXERCIȚIU 2 - Filtrare după team(spacecraft) și status ACTIVE

    public List<String> filterActiveAstronautsBySpacecraft(String spacecraft) {

        List<Astronaut> astronauts = astronautRepo.findAll();


        return astronauts.stream()

                .filter(f -> f.getSpacecraft().equalsIgnoreCase(spacecraft)
                        && f.getStatus() == AstronautStatus.ACTIVE)

                .map(f -> String.format("[#%d] %s | %s | %s | exp=%s",
                        f.getId(),
                        f.getName(),
                        f.getSpacecraft(),
                        f.getStatus(),
                        f.getExperienceLevel()))
                .toList();
    }

}