import java.time.LocalTime;

public class ShuttleEntry {
    private final String routeName;
    private final String stopName;
    private final LocalTime departureTime;
    private final double distanceMiles;

    public ShuttleEntry(String routeName, String stopName,
                        LocalTime departureTime, double distanceMiles) {
        this.routeName = routeName;
        this.stopName = stopName;
        this.departureTime = departureTime;
        this.distanceMiles = distanceMiles;
    }

    public String getRouteName() {
        return routeName;
    }

    public String getStopName() {
        return stopName;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public double getDistanceMiles() {
        return distanceMiles;
    }
}
