package controller;

import model.MissionEvent;
import model.AstronautStatus;
import repository.MissionEventRepo;
import service.SupplyService;
import service.AstronautService;
import service.MissionEventService;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleController {

    private final MissionEventService MissionEventService;
    private final SupplyService SupplyService;
    private final AstronautService AstronautService;

    private final Scanner scanner = new Scanner(System.in);


    private final Map<Integer, MenuItem> menu = new LinkedHashMap<>();

    public ConsoleController(MissionEventService MissionEventService,
                             SupplyService SupplyService,
                             AstronautService AstronautService) {
        this.MissionEventService = MissionEventService;
        this.SupplyService = SupplyService;
        this.AstronautService = AstronautService;

        registerMenu();
    }

    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Choose option: ");

            if (choice == 0) {
                System.out.println("Bye!");
                return;
            }

            MenuItem item = menu.get(choice);
            if (item == null) {
                System.out.println("Invalid option.");
                continue;
            }

            System.out.println("--------------------------------------------------------------");
            try {
                item.action.run();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                e.printStackTrace(); // Pentru debugging
            }
            System.out.println("--------------------------------------------------------------");
        }
    }



    private void registerMenu() {
        menu.put(1, new MenuItem("Load & print counts + all drivers", this::option1));


//        menu.put(2, new MenuItem("Filter active vehicle by type and status", this::option2));
//        menu.put(3, new MenuItem("Sort drivers: skill desc, name asc", this::option3));
//        menu.put(4, new MenuItem("Write sorted drivers to data/drivers_sorted.txt", this::option4));
//        menu.put(5, new MenuItem("Compute points for first 5 events", this::option5));
//        menu.put(6, new MenuItem("Ranking Top 5 drivers by total score", this::option6));
//        menu.put(7, new MenuItem("Generate data/race_report.txt", this::option7));
    }

    private void printMenu() {
        System.out.println();
        System.out.println("============== FORMULA 1 CONSOLE ==============");
        menu.forEach((k, v) -> System.out.printf("%d. %s%n", k, v.label));
        System.out.println("0. Exit");
        System.out.println("==================================================");
    }



    //EXERCIȚIU 1
    private void option1() {
        AstronautService.printAstronautsCount();
        SupplyService.printSupplyCount();
        MissionEventService.printEventsCount();

        AstronautService.printAllAstronauts().forEach(System.out::println);
    }

//
//    //ex2
//    private void option2() {
//        // Citim type
//        String type = readNonEmpty("Input vehicle type: ");
//
//        // Citim status
//        String statusInput = readNonEmpty("Input status  ");
//        AstronautStatus status = AstronautStatus.valueOf(statusInput.toUpperCase());
//
//        // Filtrăm și afișăm
//        AstronautService.filterAstronautsByTypeAndStatus(type, status)
//                .forEach(System.out::println);
//    }
//
//    private void option3() {
//        AstronautService.sortByOwnerAscThenIdDesc()
//                .forEach(System.out::println);
//    }
//
//    private void option4() {
//        AstronautService.saveSortedAstronautsToFile();
//        System.out.println("Saved to data/vehicles_sorted.txt");
//    }
//
//    private void option5() {
//        MissionEventService.calculateAndPrintRiskScore()
//                .forEach(System.out::println);
//    }
//
//    private void option6() {
//        AstronautService.printTop5AstronautsRanking();
//    }
//
//    private void option7() {
//        MissionEventService.generateTrafficReport();
//        System.out.println("Generated data/race_report.txt");
//    }




    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine();
            if (s != null && !s.trim().isEmpty()) return s.trim();
            System.out.println("Value must not be empty.");
        }
    }



    private static class MenuItem {
        final String label;
        final Runnable action;

        MenuItem(String label, Runnable action) {
            this.label = label;
            this.action = action;
        }
    }
}