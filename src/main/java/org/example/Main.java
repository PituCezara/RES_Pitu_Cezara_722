package org.example;

import controller.ConsoleController;
import service.SupplyService;
import service.AstronautService;
import service.MissionEventService;
public class Main {
    public static void main(String[] args) {
        // Creăm instanțe ale serviciilor
        MissionEventService missionEventService = new MissionEventService();
        SupplyService supplyService = new SupplyService();
        AstronautService astronautService = new AstronautService();

        // Creăm controller-ul și îi pasăm serviciile
        ConsoleController controller = new ConsoleController(
                missionEventService,
                supplyService,
                astronautService
        );

        // Pornim aplicația
        controller.run();
    }
}