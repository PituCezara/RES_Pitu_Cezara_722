package service;
import model.MissionEvent;
import repository.MissionEventRepo;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

import model.MissionEventType;

import static model.MissionEventType.*;

public class MissionEventService {
    // Repository-ul pentru evenimente
    private final MissionEventRepo missionEventRepo;

    public MissionEventService() {
        this.missionEventRepo = new MissionEventRepo(Path.of("data/events.json"));
    }

    //EXERCIȚIU 1 - Afișează numărul de evenimente încărcate

    public void printEventsCount() {
        long count = missionEventRepo.count();
        System.out.printf("Events loaded: %d%n", count);
    }

    /**
     * EXERCIȚIU 5 - Calcul puncte pentru evenimente
     *
     * Calculează computedPoints :
     ● EVA → computedPoints = basePoints + 2 * day 
     ● SYSTEM_FAILURE → computedPoints = basePoints - 3 - day 
     ● SCIENCE → computedPoints = basePoints + (day % 4) 
     ● MEDICAL → computedPoints = basePoints - 2 * (day % 3) 
     ● COMMUNICATION → computedPoints = basePoints + 5 
     *
     *
     */
    public List<String> calculateAndPrintMissionEventPoints() {
// Obținem primele 5 evenimente
        List<MissionEvent> events = missionEventRepo.findAll()
                .stream()
                .limit(5)
                .toList();

// Calculăm punctele și formatăm output-ul
        return events.stream()
                .map(event -> {

                    Integer computedPoints = switch (event.getType()) {
                        case EVA ->
                                event.getBasePoints() + 2 * event.getDay();
                        case SYSTEM_FAILURE ->
                                event.getBasePoints() - 3 - event.getDay();
                        case SCIENCE ->
                                event.getBasePoints()  + ( event.getDay() % 4 );
                        case MEDICAL ->
                                event.getBasePoints() - 2 * (event.getDay() % 3);
                        case COMMUNICATION ->
                                event.getBasePoints() + 5;
                    };
// output
                    return String.format("Event %d -> raw=%d -> computed=%d",
                            event.getId(),
                            event.getBasePoints(),
                            computedPoints);
                })
                .toList();
    }

    //EXERCITIUL 6

    /**
     * Helper - Returnează toate evenimentele unui fahrer
     */
    public List<MissionEvent> getEventsByAstornautId(Integer astronautId) {
        return missionEventRepo.findAll().stream()
                .filter(event -> Objects.equals(event.getAstronautId(), astronautId))
                .toList();
    }
    /**
     * Helper - Calculează punctele totale
     */
    public Integer getTotalComputedPointsByAstronautId(Integer astronautId) {
        List<MissionEvent> events = getEventsByAstornautId(astronautId);

        return events.stream().mapToInt(event -> {
            return switch (event.getType()) {
                case EVA ->
                        event.getBasePoints() + 2 * event.getDay();
                case SYSTEM_FAILURE ->
                        event.getBasePoints() - 3 - event.getDay();
                case SCIENCE ->
                        event.getBasePoints()  + ( event.getDay() % 4 );
                case MEDICAL ->
                        event.getBasePoints() - 2 * (event.getDay() % 3);
                case COMMUNICATION ->
                        event.getBasePoints() + 5;
            };
        }).sum();
    }
}
