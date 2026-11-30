import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FlexiGoService service = new FlexiGoService();
        if (!service.loadSchedules("data/flexigo_routes.csv")) {
            System.out.println("Error: Could not load data");
            return;
        }
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("==== Purdue FlexiGo Shuttle Advisor ====");
        System.out.println("Available stops:");
        ArrayList<String> stops = service.getAvailableStops();
        for (int i = 0; i < stops.size(); i++) {
            System.out.println("- " + stops.get(i));
        }
        while (true) {
            System.out.print("\nEnter stop name (or 'quit' to exit): ");
            String stop = scanner.nextLine().trim();
            if (stop.equalsIgnoreCase("quit")) {//fix Ignore case if no work
                break;
            }
            if (stop.isEmpty()) {
                System.out.println("Stop Name cannot be empty.");
                continue;
            }

            System.out.print("Enter current time (24-Hour, HH:MM, e.g. 08:05): ");
            String timeInput = scanner.nextLine().trim();
            LocalTime currentTime;
<<<<<<< HEAD

=======
            
>>>>>>> 8d4a9fa7511cb6a22ae1db507158b9d62380541b
            try {
                currentTime = LocalTime.parse(timeInput);
            } catch (Exception e) {
                // Catch bad time formatting so invalid input does not crash the app.
                System.out.println("Invalid time format. Use HH:MM (24-hour, e.g. 03:45).");
                continue;
            }
            System.out.println(service.getRecommendation(stop, currentTime));
        }

        scanner.close();
        System.out.println("Goodbye and thanks for using FlexiGoService!");
    }
}
