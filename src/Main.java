import java.io.FileNotFoundException;
import java.util.HashMap;
import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        // Get file with IDs
        File idFile = new File("resources/IDs.txt");

        // Initialise Scanner
        Scanner c = new Scanner(idFile);

        // ID - Number of occurrences
        HashMap<Integer, Integer> idMap = new HashMap<>();

        // Initialise array to hold frequent values
        int[] topKeys = new int[3];

        // Initialise array with top frequencies
        int[] topFrequencies = new int[3];

        // Add all values with the times they reoccur to hashmap
        while (c.hasNextLine()) {
            int idNumber = Integer.parseInt(c.next());

            idMap.put(idNumber, idMap.getOrDefault(idNumber, 1) + 1);
        }

        // Sort all values and keys by their highest
        for (int key : idMap.keySet()) {
            int frequency = idMap.get(key);
            for (int i = 0; i < topKeys.length; i++) {
                if (frequency > topFrequencies[i]) {
                    for (int j = topKeys.length - 1; j > i; j--) {
                        topKeys[j] = topKeys[j - 1];
                        topFrequencies[j] = topFrequencies[j - 1];
                    }

                    topKeys[i] = key;
                    topFrequencies[i] = frequency;

                    break;
                }
            }
        }

        // Calculate total of top keys multiplied together
        int total = 1;
        for (int x : topKeys) {
            total *= x;
        }

        System.out.println(total);
    }
}