package service;
import model.Astronaut;
import model.AstronautStatus;
import repository.AstronautRepo;
import java.nio.file.Path;
import java.util.List;
public class AstronautService {
    // Repository-ul pentru accesul la date
    private final AstronautRepo astronautRepo;
    private final MissionEventService eventService = new MissionEventService();
    private final SupplyService supllyService = new SupplyService();

     ///Constructor - inițializează repository-ul cu calea către JSON

    public AstronautService() {
        this.astronautRepo = new AstronautRepo(Path.of("data/astronauts.json"));
    }

     ///EXERCIȚIU 1 - Afișează numărul de astronauti încărcați

    public void printAstronautsCount() {
        long count = astronautRepo.count();
        System.out.printf("Astronauts loaded: %d%n", count);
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

    /// EXERCIȚIU 2 - Filtrare după spacecraft și status ACTIVE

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

    /**
     * EXERCIȚIU 3 - Sortare
     *
     * Sortează astron după:
     * 1. expLevel descresc
     * 2. La egalitate: name cresc
     *
     */
    public List<String> sortByLevelDescThenNameAsc() {
        // Obținem toți astornautii din repository
        List<Astronaut> astronauts = astronautRepo.findAll();

        // Sortăm și formatăm
        return astronauts.stream()
                .sorted((f1, f2) -> {
                    int levelCompare = Integer.compare(f2.getExperienceLevel(), f1.getExperienceLevel());
                    if (levelCompare != 0) {
                        return levelCompare;
                    }

                    return f1.getName().compareToIgnoreCase(f2.getName());
                })

                .map(f -> String.format("[#%d] %s | %s | %s | exp=%s",
                        f.getId(),
                        f.getName(),
                        f.getSpacecraft(),
                        f.getStatus(),
                        f.getExperienceLevel()))
                .toList();
    }
/// ordonam in ordine inversa ca sa salvam in fisier
    public List<String> sortByLeveAscThenNameAsc() {
        // Obținem toți astornautii din repository
        List<Astronaut> astronauts = astronautRepo.findAll();

        // Sortăm și formatăm
        return astronauts.stream()
                .sorted((f1, f2) -> {
                    int levelCompare = Integer.compare(f1.getExperienceLevel(), f2.getExperienceLevel());
                    if (levelCompare != 0) {
                        return levelCompare;
                    }

                    return f2.getName().compareToIgnoreCase(f1.getName());
                })

                .map(f -> String.format("[#%d] %s | %s | %s | exp=%s",
                        f.getId(),
                        f.getName(),
                        f.getSpacecraft(),
                        f.getStatus(),
                        f.getExperienceLevel()))
                .toList();
    }

    ///EXERCIȚIU 4 - Salvare în fișier

    public void saveSortedAstronautsToFile() {

        List<String> sortedAstronauts = sortByLeveAscThenNameAsc();


        Path filePath = Path.of("data/astronauts_sorted.txt");

        try {

            java.nio.file.Files.write(filePath, sortedAstronauts);

        } catch (Exception e) {

            System.err.println("Error writing to file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /// EXERCITIUL 6 
    /**
     * Clasa intern pentru ranking
     */
    private static class RankingEntry {
        private final Astronaut astronaut;
        private final int score;
        public RankingEntry(Astronaut astronaut, int score) {
            this.astronaut = astronaut;
            this.score = score;
        }
        public Astronaut getAstronaut() { return astronaut; }
        public int getScore() { return score; }
    }

}