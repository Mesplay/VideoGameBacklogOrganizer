package GameOrganizer;
public class Game {
    private String title;
    private int estimatedHours;
    private String status;

    public Game(String title, int estimatedHours) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be blank.");
        }

        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("Estimated hours must be greater than zero.");
        }

        this.title = title.trim();
        this.estimatedHours = estimatedHours;
        this.status = "Backlog";
    }

    public String getTitle() {
        return title;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status cannot be blank.");
        }

        this.status = status;
    }

    @Override
    public String toString() {
        return title + " - " + estimatedHours + " hours - " + status;
    }
}
