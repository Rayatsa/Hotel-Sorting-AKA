import java.util.List;

public interface SortStrategy {
    SortMetrics sort(List<Reservation> reservations);
    String getName();
}
