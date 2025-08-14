
package roadaccidentreport;
import java.util.Scanner;

public class RoadAccidentReport {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] cities = {"Cape Town", "Johannesburg", "Port Elizabeth"};
        int[] carAccidents = new int[cities.length];
        int[] bikeAccidents = new int[cities.length];

        for (int i = 0; i < cities.length; i++) {
            System.out.print("Enter the number of car accidents for " + cities[i] + ": ");
            carAccidents[i] = scanner.nextInt();

            System.out.print("Enter the number of motor bike accidents for " + cities[i] + ": ");
            bikeAccidents[i] = scanner.nextInt();
        }

        System.out.println("\nRoad Accident Report");
        System.out.println();
        System.out.printf("%-15s %-5s %-12s%n", "City", "Car", "Motor Bike");
        System.out.println("-------------------------------");

        for (int i = 0; i < cities.length; i++) {
            System.out.printf("%-15s %-5d %-12d%n", cities[i], carAccidents[i], bikeAccidents[i]);
        }

        scanner.close();
    }
}
