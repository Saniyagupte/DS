//Fully correct final code

import java.util.*;

public class Ring {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] process = new int[n];

        // Input process IDs
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            process[i] = sc.nextInt();
        }

        // Show logical ring
        System.out.print("\nLogical Ring: ");
        for (int i = 0; i < n; i++) {
            System.out.print(process[i] + " -> ");
        }
        System.out.println(process[0]);

        // NOW USING INDEX ONLY
        System.out.print("\nEnter failed process index: ");
        int failed = sc.nextInt();

        System.out.print("Enter initiator index: ");
        int initiator = sc.nextInt();

        int max = -1;

        System.out.println("\nElection Message Passing:");

        int i = initiator;

        do {

            // skip failed INDEX
            if (i != failed) {

                System.out.println("Process " + process[i]
                        + " passes election message");

                if (process[i] > max) {
                    max = process[i];
                }
            }

            i = (i + 1) % n;

        } while (i != initiator);

        System.out.println("\nElection Completed");
        System.out.println("New Coordinator is Process " + max);

        sc.close();
    }
}