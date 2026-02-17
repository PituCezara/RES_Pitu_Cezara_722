package org.example;

import controller.ConsoleController;
import service.SupplyService;
import service.AstronautService;
import service.MissionEventService;
public class Main {
    public static void main(String[] args) {
        // Cream instanțe ale serviciilor
        MissionEventService missionEventService = new MissionEventService();
        SupplyService supplyService = new SupplyService();
        AstronautService astronautService = new AstronautService();

        // Cram controller si  pasam serviciile
        ConsoleController controller = new ConsoleController(
                missionEventService,
                supplyService,
                astronautService
        );


        controller.run();
    }
}