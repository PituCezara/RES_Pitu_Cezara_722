package service;
import model.Supply;
import repository.SupplyRepo;
import java.nio.file.Path;
public class SupplyService {
    // Repository-ul pentru evenimente
    private final SupplyRepo supplyRepo;

    public SupplyService() {
        this.supplyRepo = new SupplyRepo(Path.of("data/supplies.json"));
    }

    public void printSupplyCount() {
        long count = supplyRepo.count();
        System.out.printf("Events loaded: %d%n", count);
    }
}
