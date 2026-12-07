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
        int[] bottomKeys = new int[3];

        // Initialise array with top frequencies
        int[] topFrequencies = new int[3];
        int[] bottomFrequencies = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};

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

        for (int key : idMap.keySet()) {

            int frequency = idMap.get(key);

            for (int i = 0; i < bottomKeys.length; i++) {

                if (frequency < bottomFrequencies[i]) {

                    for (int j = bottomKeys.length - 1; j > i; j--) {
                        bottomKeys[j] = bottomKeys[j - 1];
                        bottomFrequencies[j] = bottomFrequencies[j - 1];
                    }

                    bottomKeys[i] = key;
                    bottomFrequencies[i] = frequency;

                    break;
                }
            }
        }

        // Calculate total of top keys multiplied together
        int highestTotal = 1;
        for (int x : topKeys) {
            System.out.println(x);
            highestTotal *= x;
        }

        int lowestTotal = 1;
        for (int x : bottomKeys) {
            System.out.println(x);
            lowestTotal *= x;
        }

        System.out.println(highestTotal);
        System.out.println(lowestTotal);
    }
}