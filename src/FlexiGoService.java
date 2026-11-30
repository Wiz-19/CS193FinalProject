import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalTime;
import java.util.ArrayList;

public class FlexiGoService {
    private ArrayList<ShuttleEntry> entries;

    public FlexiGoService() {
        entries = new ArrayList<ShuttleEntry>();
    }

    public boolean loadSchedules(String filePath) {
        entries.clear();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                parseLine(line);
            }
            reader.close();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    private void parseLine(String line) {
        String[] parts = line.split(",");
        if (parts.length < 4) {
            return;
        }
        try {
            String route = parts[0].trim();
            String stop = parts[1].trim();
            LocalTime time = LocalTime.parse(parts[2].trim());
            double distance = Double.parseDouble(parts[3].trim());
            entries.add(new ShuttleEntry(route, stop, time, distance));
        } catch (Exception e) {
            // Skip bad rows so one broken line in the CSV does not crash the program.
        }
    }

    public ShuttleEntry findNextShuttle(String stopName, LocalTime currentTime) {
        ShuttleEntry best = null;
        for (int i = 0; i < entries.size(); i++) {
            ShuttleEntry entry = entries.get(i);
            if (entry.getStopName().equalsIgnoreCase(stopName)) {
                if (!entry.getDepartureTime().isBefore(currentTime)) {
                    if (best == null || entry.getDepartureTime().isBefore(best.getDepartureTime())) {
                        best = entry;
                    }
                }
            }
        }
        return best;
    }

    public int getWaitMinutes(LocalTime currentTime, LocalTime departureTime) {
        int currentTotal = currentTime.getHour() * 60 + currentTime.getMinute();
        int departureTotal = departureTime.getHour() * 60 + departureTime.getMinute();
        return departureTotal - currentTotal;
    }

    public String getRecommendation(String stopName, LocalTime currentTime) {
        ShuttleEntry next = findNextShuttle(stopName, currentTime);
        if (next == null) {
            return "No upcoming shuttles for " + stopName
                + ". Recommendation: Request an On-Demand FlexiGo ride.";
        }
        int waitMin = getWaitMinutes(currentTime, next.getDepartureTime());
        String info = "Next shuttle: " + next.getRouteName()
            + " at " + next.getDepartureTime()
            + " (" + next.getStopName() + ", " + next.getDistanceMiles() + " mi)"
            + " | Wait: " + waitMin + " min. ";
        if (waitMin < 10) {
            return info + "Recommendation: Take the scheduled shuttle.";
        }
        return info + "Recommendation: Request an On-Demand FlexiGo ride or find other means of transportation.";
    }

    public ArrayList<String> getAvailableStops() {
        ArrayList<String> stops = new ArrayList<String>();
        for (int i = 0; i < entries.size(); i++) {
            String stop = entries.get(i).getStopName();
            if (!stops.contains(stop)) {
                stops.add(stop);
            }
        }
        return stops;
    }
}
