public class ReviewManager {

    // A first review starts with: Hard = 1, Good = 3, Easy = 7 days.
    // Later reviews adjust the previous interval.
    public int calculateNextInterval(Flashcard card, int rating) {
        int previous = card.getIntervalDays();

        switch (rating) {
            case 1: // Hard
                return Math.max(1, (int) Math.round(previous * 1.2));
            case 2: // Good
                return previous == 0 ? 3 : Math.max(2, previous * 2);
            case 3: // Easy
                return previous == 0 ? 7 : Math.max(4, previous * 3);
            default:
                throw new IllegalArgumentException("Rating must be 1, 2 or 3.");
        }
    }

    public String ratingName(int rating) {
        switch (rating) {
            case 1: return "Hard";
            case 2: return "Good";
            case 3: return "Easy";
            default: return "Unknown";
        }
    }
}
