//Fully correct codes 

import java.util.*;

public class Bully {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] processId = new int[n];

        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            processId[i] = sc.nextInt();
        }

        System.out.print("Enter index of failure detector: ");
        int initiator = sc.nextInt();

        int initiatorId = processId[initiator];
        int coordinatorId = initiatorId;

        System.out.println("\nProcess " + initiatorId + " starts election");

        // Step 1: send election to higher processes
        for (int i = 0; i < n; i++) {

            if (processId[i] > initiatorId) {

                System.out.println("Process " + initiatorId +
                        " sends ELECTION to Process " + processId[i]);

                System.out.println("Process " + processId[i] +
                        " replies OK");

                coordinatorId = processId[i];
            }
        }

        // Step 2: select highest process as coordinator
        for (int i = 0; i < n; i++) {

            if (processId[i] > coordinatorId) {
                coordinatorId = processId[i];
            }
        }

        System.out.println("\nProcess " + coordinatorId +
                " is NEW COORDINATOR");

        sc.close();
    }
}