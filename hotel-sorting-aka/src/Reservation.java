public class Reservation {
    private int id;
    private int leadTime;
    private int arrivalYear;
    private String arrivalMonth;

    public Reservation(int id, int leadTime, int arrivalYear, String arrivalMonth) {
        this.id = id;
        this.leadTime = leadTime;
        this.arrivalYear = arrivalYear;
        this.arrivalMonth = arrivalMonth;
    }

    public int getId() { return id; }
    public int getLeadTime() { return leadTime; }
    public int getArrivalYear() { return arrivalYear; }
    public String getArrivalMonth() { return arrivalMonth; }

    @Override
    public String toString() {
        return String.format("[ID:%04d] LeadTime: %3d hari | Kedatangan: %s %d", 
                             id, leadTime, arrivalMonth, arrivalYear);
    }
}