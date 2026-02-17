package service;
import model.Supply;
import repository.SupplyRepo;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class SupplyService {
    // Repository-ul pentru evenimente
    private final SupplyRepo supplyRepo;

    public SupplyService() {
        this.supplyRepo = new SupplyRepo(Path.of("data/supplies.json"));
    }

    public void printSupplyCount() {
        long count = supplyRepo.count();
        System.out.printf("Supplies loaded: %d%n", count);
    }

    //EXERCITIUL 6

    /**
     * Helper - Returnează toate value supply unui fahrer
     */
    public List<Supply> getSupplyByAstronautId(Integer astronautId) {
        return supplyRepo.findAll().stream()
                .filter(supply -> Objects.equals(supply.getAstronautId(), astronautId))
                .toList();
    }
    /**
     * Helper - Calculează totalul de values
     */
    public Integer calculateTotalValueByAstronautId(Integer astronautId) {
        List<Supply> supplyn = getSupplyByAstronautId(astronautId);
        return supplyn.stream()
                .mapToInt(Supply::getValue)
                .sum();
    }
}
