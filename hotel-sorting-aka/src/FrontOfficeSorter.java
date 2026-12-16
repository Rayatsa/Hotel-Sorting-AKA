import java.util.List;

public class FrontOfficeSorter {
    private SortStrategy strategy;

    public FrontOfficeSorter(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public SortMetrics executeSort(List<Reservation> reservations) {
        return strategy.sort(reservations);
    }
}