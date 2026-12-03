import java.io.Serializable;
import java.time.LocalDate;

public class Flashcard implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String question;
    private String answer;
    private LocalDate createdDate;
    private LocalDate lastReviewedDate;
    private LocalDate nextReviewDate;
    private int intervalDays;
    private int repetitions;
    private String lastRating;

    public Flashcard(int id, String question, String answer) {
        this.id = id;
        this.question = question;
        this.answer = answer;
        this.createdDate = LocalDate.now();
        this.lastReviewedDate = null;
        this.nextReviewDate = LocalDate.now();
        this.intervalDays = 0;
        this.repetitions = 0;
        this.lastRating = "Not reviewed";
    }

    public int getId() { return id; }
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getLastReviewedDate() { return lastReviewedDate; }
    public LocalDate getNextReviewDate() { return nextReviewDate; }
    public int getIntervalDays() { return intervalDays; }
    public int getRepetitions() { return repetitions; }
    public String getLastRating() { return lastRating; }

    public void recordReview(String rating, int newInterval) {
        lastReviewedDate = LocalDate.now();
        intervalDays = newInterval;
        nextReviewDate = LocalDate.now().plusDays(newInterval);
        repetitions++;
        lastRating = rating;
    }
}
