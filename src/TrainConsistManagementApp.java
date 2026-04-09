import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<String> bogies = new ArrayList<>();

        System.out.println("Initial bogie count: " + bogies.size());

        List<Bogie> passengerBogies = new ArrayList<>();

        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair", 60));
        passengerBogies.add(new Bogie("First Class", 24));
        passengerBogies.add(new Bogie("Sleeper", 72));  // Duplicate for previous grouping test

        passengerBogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        System.out.println("Sorted bogies by capacity: " + passengerBogies);

        List<Bogie> filteredBogies = filterBogiesByCapacity(passengerBogies, 60);

        System.out.println("Filtered bogies (capacity > 60): " + filteredBogies);

        Map<String, List<Bogie>> groupedBogies = groupBogiesByType(passengerBogies);

        System.out.println("Grouped bogies by type: " + groupedBogies);

        int totalCapacity = calculateTotalCapacity(passengerBogies);

        System.out.println("Total seating capacity: " + totalCapacity);

        // UC11 Examples (from previous)
        String trainId = "TRN-1234";
        String cargoCode = "PET-AB";
        System.out.println("Train ID '" + trainId + "' is valid: " + isValidTrainId(trainId));
        System.out.println("Cargo Code '" + cargoCode + "' is valid: " + isValidCargoCode(cargoCode));

        // UC12 Example (from previous)
        List<GoodsBogie> goodsBogies = new ArrayList<>();
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Open", "Coal"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));  // Valid

        boolean isCompliant = isSafetyCompliant(goodsBogies);
        System.out.println("Train is safety compliant: " + isCompliant);

        // UC13 Benchmarking
        List<Bogie> largeBogies = generateLargeBogieList(10000);  // Large dataset

        long loopTime = measureLoopFilterTime(largeBogies, 60);
        System.out.println("Loop-based filter time: " + loopTime + " ns");

        long streamTime = measureStreamFilterTime(largeBogies, 60);
        System.out.println("Stream-based filter time: " + streamTime + " ns");
    }

    public static List<Bogie> loopFilterBogies(List<Bogie> bogies, int threshold) {
        List<Bogie> result = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.getCapacity() > threshold) {
                result.add(b);
            }
        }
        return result;
    }

    public static List<Bogie> streamFilterBogies(List<Bogie> bogies, int threshold) {
        return bogies.stream()
                .filter(b -> b.getCapacity() > threshold)
                .collect(Collectors.toList());
    }

    public static long measureLoopFilterTime(List<Bogie> bogies, int threshold) {
        long start = System.nanoTime();
        loopFilterBogies(bogies, threshold);
        long end = System.nanoTime();
        return end - start;
    }

    public static long measureStreamFilterTime(List<Bogie> bogies, int threshold) {
        long start = System.nanoTime();
        streamFilterBogies(bogies, threshold);
        long end = System.nanoTime();
        return end - start;
    }

    private static List<Bogie> generateLargeBogieList(int size) {
        List<Bogie> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(new Bogie("Test", (i % 100) + 1));  // Varied capacities
        }
        return list;
    }
    public static int[] bubbleSortCapacities(int[] capacities) {
        int[] sorted = capacities.clone();  // Copy to avoid modifying original
        int n = sorted.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted[j] > sorted[j + 1]) {
                    int temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }
        return sorted;
    }
}public class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}