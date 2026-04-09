import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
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
    }

    public static List<Bogie> filterBogiesByCapacity(List<Bogie> bogies, int threshold) {
        return bogies.stream()
                .filter(b -> b.getCapacity() > threshold)
                .collect(Collectors.toList());
    }

    public static Map<String, List<Bogie>> groupBogiesByType(List<Bogie> bogies) {
        return bogies.stream()
                .collect(Collectors.groupingBy(Bogie::getName));
    }

    public static int calculateTotalCapacity(List<Bogie> bogies) {
        return bogies.stream()
                .mapToInt(Bogie::getCapacity)
                .reduce(0, Integer::sum);
    }
}