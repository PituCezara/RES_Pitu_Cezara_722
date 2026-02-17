package service;
import model.MissionEvent;
import repository.MissionEventRepo;
import java.nio.file.Path;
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
}
