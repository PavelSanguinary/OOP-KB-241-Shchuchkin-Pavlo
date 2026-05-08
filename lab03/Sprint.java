public class Sprint {
    private int capacity;
    private int ticketsLimit;
    private Ticket[] tickets;
    private int count;
    public Sprint(int capacity, int ticketsLimit) {
        this.capacity = capacity;
        this.ticketsLimit = ticketsLimit;
        this.tickets = new Ticket[ticketsLimit];
        this.count = 0;
    }
    public boolean addUserStory(UserStory userStory) {
        if (userStory == null || userStory.isCompleted()) {
            return false;
        }
        if (count >= ticketsLimit) {
            return false;
        }
        if (getTotalEstimate() + userStory.getEstimate() > capacity) {
            return false;
        }
        tickets[count] = userStory;
        count++;
        return true;
    }
    public boolean addBug(Bug bugReport) {
        if (bugReport == null || bugReport.isCompleted()) {
            return false;
        }
        if (count >= ticketsLimit) {
            return false;
        }
        if (getTotalEstimate() + bugReport.getEstimate() > capacity) {
            return false;
        }
        tickets[count] = bugReport;
        count++;
        return true;
    }
    public Ticket[] getTickets() {
        Ticket[] result = new Ticket[count];
        for (int i = 0; i < count; i++) {
            result[i] = tickets[i];
        }
        return result;
    }
    public int getTotalEstimate() {
        int sum = 0;

        for (int i = 0; i < count; i++) {
            sum += tickets[i].getEstimate();
        }
        return sum;
    }
}