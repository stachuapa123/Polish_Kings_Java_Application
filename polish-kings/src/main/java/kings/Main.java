package kings;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.Collectors;

// Lab 3 (Java SE) - run this class on its own, the Spring application starts from PolishKingsApplication
public class Main {

    private static final String FILE_NAME = "dynasties.bin";

    public static void main(String[] args) {
        List<Dynasty> dynasties = createDynasties();

        System.out.println("=====  2: (original order) =====");
        printDynasties(dynasties);


        System.out.println("\n===== 3: (set of all kings) =====");
        Set<King> allKings = dynasties.stream()
                .flatMap(dynasty -> dynasty.getKings().stream())
                .collect(Collectors.toSet());

        allKings.stream()
                .forEach(king -> System.out.println(king));

        System.out.println("\n=====  4: kings which are on polish banknotes by years =====");
        allKings.stream()
                .filter(king -> king.getPower() > 0)
                .sorted(Comparator.comparingInt(King::getDeath_year))
                .forEach(king -> System.out.println(king));

        System.out.println("\n===== 5: DTOs in natural order =====");
        List<KingDTO> dtos = allKings.stream()
                .map(king -> KingDTO.from(king))
                .sorted()
                .collect(Collectors.toList());

        dtos.forEach(dto -> System.out.println(dto));

        System.out.println("\n===== 6: ");
        saveDynasties(dynasties);
        List<Dynasty> loaded = loadDynasties();
        printDynasties(loaded);

        System.out.println("\n=====  7: parallel  =====");
        for (int poolSize : new int[]{1, 2, 3, 14}) {
            runInPool(dynasties, poolSize);
        }
    }


    // Lab 4, task 4: also used by InitializeData
    static List<Dynasty> createDynasties() {
        Dynasty piast = Dynasty.builder().name("Piast Dynasty").established(960).build();
        Dynasty jagiellonian = Dynasty.builder().name("Jagiellonian Dynasty").established(1386).build();
        Dynasty free_election = Dynasty.builder().name("Free Election").established(1573).build();

        piast.addKing(King.builder().name("Mieszko I").deathYear(992).banknote(10).build());
        piast.addKing(King.builder().name("Boleslaw Chrobry").deathYear(1025).banknote(20).build());
        piast.addKing(King.builder().name("Wladyslaw Lokietek").deathYear(1333).banknote(0).build());
        piast.addKing(King.builder().name("Kazimierz Wielki").deathYear(1370).banknote(50).build());

        jagiellonian.addKing(King.builder().name("Zygmund Stary").deathYear(1548).banknote(200).build());
        jagiellonian.addKing(King.builder().name("Zygmund August").deathYear(1572).banknote(0).build());
        jagiellonian.addKing(King.builder().name("Kazimierz Jagiellonczyk").deathYear(1434).banknote(100).build());

        free_election.addKing(King.builder().name("Jan III Sobieski").deathYear(1696).banknote(500).build());
        free_election.addKing(King.builder().name("Stefan Batory").deathYear(1586).banknote(0).build());
        free_election.addKing(King.builder().name("Stanislaw AP").deathYear(1798).banknote(0).build());
        free_election.addKing(King.builder().name("Henryk Walezy").deathYear(1589).banknote(0).build());

        List<Dynasty> dynasties = new ArrayList<>();
        dynasties.add(piast);
        dynasties.add(jagiellonian);
        dynasties.add(free_election);
        return dynasties;
    }

    private static void printDynasties(List<Dynasty> dynasties) {
        dynasties.forEach(dynasty -> {
            System.out.println(dynasty);
            dynasty.getKings().forEach(king -> System.out.println("    " + king));

        });



    }
    private static void saveDynasties(List<Dynasty> dynasties) {
        try (OutputStream os = new FileOutputStream(FILE_NAME);
             ObjectOutputStream oos = new ObjectOutputStream(os)) {
            oos.writeObject(dynasties);

        } catch (IOException ex) {
            System.out.println("Could not save: " + ex.getMessage());
        }
    }


    private static List<Dynasty> loadDynasties() {
        try (InputStream is = new FileInputStream(FILE_NAME);
             ObjectInputStream ois = new ObjectInputStream(is)) {
            return (List<Dynasty>) ois.readObject();

        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Could not load: " + ex.getMessage());
            return new ArrayList<>();
        }
    }

    private static void runInPool(List<Dynasty> dynasties, int poolSize) {
        System.out.println("\n--- pool size " + poolSize + " ---");
        ForkJoinPool pool = new ForkJoinPool(poolSize);
        long start = System.currentTimeMillis();
        try {

            pool.submit(() -> dynasties.parallelStream()
                    .forEach(dynasty -> processDynasty(dynasty))
            ).get();
        } catch (InterruptedException | ExecutionException ex) {
            System.out.println("Error: " + ex.getMessage());
        } finally {
            pool.shutdown();

        }
        long time = System.currentTimeMillis() - start;
        System.out.println("pool size " + poolSize + " finished in  " + time + " ms");
    }


    private static void processDynasty(Dynasty dynasty) {
        String thread = Thread.currentThread().getName();
        dynasty.getKings().forEach(king -> {
            try {
                Thread.sleep(267);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
            System.out.println("[" + thread + "] " + dynasty.getName() + " -> " + king.getName());
        });
    }

}

