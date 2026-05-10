//Final correct code 

import java.util.*;

public class Berkeley {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        int[] clock = new int[n];
        int sum = 0;

        // Input clocks (node 0 = master)
        for (int i = 0; i < n; i++) {
            System.out.print("Clock of Node " + i + ": ");
            clock[i] = sc.nextInt();
        }

        // Step 1: Master collects time and computes average
        System.out.println("\nNode 0 is Coordinator (Master)");

        for (int i = 0; i < n; i++) {
            sum += clock[i];
        }

        int avg = sum / n;

        System.out.println("Calculated Average Time = " + avg);

        // Step 2: Master sends adjustment
        System.out.println("\nAdjustments:");

        for (int i = 0; i < n; i++) {
            int diff = avg - clock[i];
            System.out.println("Node " + i + " adjust by " + diff);
            clock[i] += diff;
        }

        // Step 3: Final synchronized clocks
        System.out.println("\nSynchronized Clocks:");

        for (int i = 0; i < n; i++) {
            System.out.println("Node " + i + " -> " + clock[i]);
        }

        sc.close();
    }
}