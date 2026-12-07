package kings;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

// Lab 4, task 5: command line interface
@Component
public class ApplicationCommand implements CommandLineRunner {

    private final DynastyService dynastyService;
    private final KingService kingService;

    @Autowired
    public ApplicationCommand(DynastyService dynastyService, KingService kingService) {
        this.dynastyService = dynastyService;
        this.kingService = kingService;
    }

    @Override
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Commands: help, dynasties, kings, add, delete, exit");

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            try {
                switch (line) {
                    case "help" -> System.out.println("Commands: help, dynasties, kings, add, delete, exit");
                    case "dynasties" -> printNumbered(dynastyService.findAll());
                    case "kings" -> printNumbered(kingService.findAll());
                    case "add" -> {
                        System.out.print("name: ");
                        String name = scanner.nextLine();
                        System.out.print("death year: ");
                        int deathYear = Integer.parseInt(scanner.nextLine());
                        System.out.print("banknote: ");
                        int banknote = Integer.parseInt(scanner.nextLine());
                        List<Dynasty> dynasties = printNumbered(dynastyService.findAll());
                        System.out.print("dynasty number: ");
                        Dynasty dynasty = dynasties.get(Integer.parseInt(scanner.nextLine()) - 1);
                        King king = King.builder().name(name).deathYear(deathYear).banknote(banknote).build();
                        king.setDynasty(dynasty);
                        kingService.create(king);
                    }
                    case "delete" -> {
                        List<King> kings = printNumbered(kingService.findAll());
                        System.out.print("king number: ");
                        kingService.delete(kings.get(Integer.parseInt(scanner.nextLine()) - 1).getId());
                    }
                    case "exit" -> {
                        return;
                    }
                    default -> System.out.println("Unknown command: " + line);
                }
            } catch (NumberFormatException | IndexOutOfBoundsException ex) {
                System.out.println("Wrong number");
            }
        }
    }

    // prints the list in natural order with numbers and returns it in that order
    private <T extends Comparable<T>> List<T> printNumbered(List<T> list) {
        List<T> sorted = list.stream().sorted().toList();
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ". " + sorted.get(i));
        }
        return sorted;
    }
}
