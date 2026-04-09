import java.util.ArrayList;
import java.util.Arrays;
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

        try {
            passengerBogies.add(new Bogie("Sleeper", 72));
            passengerBogies.add(new Bogie("AC Chair", 60));
            passengerBogies.add(new Bogie("First Class", 24));
            passengerBogies.add(new Bogie("Sleeper", 72));
        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        passengerBogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        System.out.println("Sorted bogies by capacity: " + passengerBogies);

        List<Bogie> filteredBogies = filterBogiesByCapacity(passengerBogies, 60);

        System.out.println("Filtered bogies (capacity > 60): " + filteredBogies);

        Map<String, List<Bogie>> groupedBogies = groupBogiesByType(passengerBogies);

        System.out.println("Grouped bogies by type: " + groupedBogies);

        int totalCapacity = calculateTotalCapacity(passengerBogies);

        System.out.println("Total seating capacity: " + totalCapacity);

        String trainId = "TRN-1234";
        String cargoCode = "PET-AB";
        System.out.println("Train ID '" + trainId + "' is valid: " + isValidTrainId(trainId));
        System.out.println("Cargo Code '" + cargoCode + "' is valid: " + isValidCargoCode(cargoCode));

        List<GoodsBogie> goodsBogies = new ArrayList<>();
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Open", "Coal"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));

        boolean isCompliant = isSafetyCompliant(goodsBogies);
        System.out.println("Train is safety compliant: " + isCompliant);

        List<Bogie> largeBogies = generateLargeBogieList(10000);

        long loopTime = measureLoopFilterTime(largeBogies, 60);
        System.out.println("Loop-based filter time: " + loopTime + " ns");

        long streamTime = measureStreamFilterTime(largeBogies, 60);
        System.out.println("Stream-based filter time: " + streamTime + " ns");

        GoodsBogie rectangular = new GoodsBogie("Rectangular");
        try {
            rectangular.assignCargo("Petroleum");
        } catch (CargoSafetyException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Cargo assignment process completed.");
        }

        GoodsBogie cylindrical = new GoodsBogie("Cylindrical");
        try {
            cylindrical.assignCargo("Petroleum");
            System.out.println("Safe assignment: " + cylindrical);
        } catch (CargoSafetyException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Cargo assignment process completed.");
        }

        int[] capacities = new int[passengerBogies.size()];
        for (int i = 0; i < passengerBogies.size(); i++) {
            capacities[i] = passengerBogies.get(i).getCapacity();
        }
        int[] sortedCapacities = bubbleSortCapacities(capacities);
        System.out.println("Sorted capacities (Bubble Sort): " + java.util.Arrays.toString(sortedCapacities));

        String[] bogieNames = {"Sleeper", "AC Chair", "First Class", "General", "Luxury"};
        Arrays.sort(bogieNames);
        System.out.println("Sorted bogie names: " + Arrays.toString(bogieNames));

        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        String searchKey = "BG309";
        boolean found = linearSearchBogieId(bogieIds, searchKey);
        System.out.println("Bogie ID " + searchKey + " found (linear): " + found);

        Arrays.sort(bogieIds);
        found = binarySearchBogieId(bogieIds, searchKey);
        System.out.println("Bogie ID " + searchKey + " found (binary): " + found);

        String[] emptyIds = {};
        try {
            found = binarySearchBogieId(emptyIds, "BG101");
        } catch (IllegalStateException e) {
            System.out.println("Error during search: " + e.getMessage());
        }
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

    public static boolean isValidTrainId(String id) {
        Pattern pattern = Pattern.compile("^TRN-\\d{4}$");
        Matcher matcher = pattern.matcher(id);
        return matcher.matches();
    }

    public static boolean isValidCargoCode(String code) {
        Pattern pattern = Pattern.compile("^PET-[A-Z]{2}$");
        Matcher matcher = pattern.matcher(code);
        return matcher.matches();
    }

    public static boolean isSafetyCompliant(List<GoodsBogie> bogies) {
        return bogies.stream()
                .allMatch(b -> !"Cylindrical".equals(b.getType()) || "Petroleum".equals(b.getCargo()));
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
            try {
                list.add(new Bogie("Test", (i % 100) + 1));
            } catch (InvalidCapacityException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return list;
    }

    public static int[] bubbleSortCapacities(int[] capacities) {
        int[] sorted = capacities.clone();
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

    public static boolean linearSearchBogieId(String[] ids, String key) {
        for (String id : ids) {
            if (id.equals(key)) {
                return true;
            }
        }
        return false;
    }

    public static boolean binarySearchBogieId(String[] ids, String key) {
        if (ids.length == 0) {
            throw new IllegalStateException("Cannot search empty bogie list");
        }
        int low = 0;
        int high = ids.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comparison = ids[mid].compareTo(key);
            if (comparison == 0) {
                return true;
            } else if (comparison < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return false;
    }
}