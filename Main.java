import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final FlashcardManager manager = new FlashcardManager();
    private static final ReviewManager reviewManager = new ReviewManager();
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("   SPACED-REPETITION FLASHCARD APP");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: addFlashcard(); break;
                case 2: viewFlashcards(); break;
                case 3: reviewDueCards(); break;
                case 4: showProgress(); break;
                case 5:
                    manager.save();
                    System.out.println("Your flashcards have been saved. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 to 5.");
            }
        }
        sc.close();
    }

    private static void showMenu() {
        System.out.println("\\n------------- MAIN MENU -------------");
        System.out.println("1. Add Flashcard");
        System.out.println("2. View All Flashcards");
        System.out.println("3. Review Due Flashcards");
        System.out.println("4. View Progress");
        System.out.println("5. Save and Exit");
        System.out.println("-------------------------------------");
    }

    private static void addFlashcard() {
        System.out.println("\\n--- ADD FLASHCARD ---");
        String question = readNonEmpty("Enter question: ");
        String answer = readNonEmpty("Enter answer: ");
        Flashcard card = manager.addCard(question, answer);
        System.out.println("Flashcard added successfully! ID: " + card.getId());
        System.out.println("It is ready for review today.");
    }

    private static void viewFlashcards() {
        System.out.println("\\n--- ALL FLASHCARDS ---");
        List<Flashcard> cards = manager.getAllCards();

        if (cards.isEmpty()) {
            System.out.println("No flashcards found. Add one first.");
            return;
        }

        for (Flashcard card : cards) {
            printCardSummary(card);
        }
    }

    private static void reviewDueCards() {
        List<Flashcard> dueCards = manager.getDueCards();

        System.out.println("\\n--- REVIEW SESSION ---");
        if (dueCards.isEmpty()) {
            System.out.println("No flashcards are due today. Great work!");
            return;
        }

        System.out.println("Cards due today: " + dueCards.size());

        for (Flashcard card : dueCards) {
            System.out.println("\\n-------------------------------------");
            System.out.println("Card ID: " + card.getId());
            System.out.println("QUESTION: " + card.getQuestion());
            System.out.println("-------------------------------------");
            System.out.print("Press Enter to reveal the answer...");
            sc.nextLine();

            System.out.println("ANSWER: " + card.getAnswer());
            System.out.println("\\nHow well did you remember?");
            System.out.println("1. Hard  - I could not remember easily");
            System.out.println("2. Good  - I remembered with some effort");
            System.out.println("3. Easy  - I remembered easily");

            int rating = readInt("Enter rating (1-3): ");
            while (rating < 1 || rating > 3) {
                System.out.println("Please enter 1, 2 or 3.");
                rating = readInt("Enter rating (1-3): ");
            }

            int interval = reviewManager.calculateNextInterval(card, rating);
            String ratingText = reviewManager.ratingName(rating);
            card.recordReview(ratingText, interval);
            manager.save();

            System.out.println("\\nReview recorded!");
            System.out.println("Rating: " + ratingText);
            System.out.println("Next review: "
                    + card.getNextReviewDate().format(DATE_FORMAT)
                    + " (in " + interval + " day(s))");
        }

        System.out.println("\\nReview session completed!");
    }

    private static void showProgress() {
        System.out.println("\\n--- YOUR PROGRESS ---");
        System.out.println("Total flashcards : " + manager.getTotalCount());
        System.out.println("Due for review   : " + manager.getDueCount());
        System.out.println("Not due yet      : "
                + (manager.getTotalCount() - manager.getDueCount()));
    }

    private static void printCardSummary(Flashcard card) {
        System.out.println("\\nID: " + card.getId());
        System.out.println("Question       : " + card.getQuestion());
        System.out.println("Answer         : " + card.getAnswer());
        System.out.println("Last rating    : " + card.getLastRating());
        System.out.println("Review interval: " + card.getIntervalDays() + " day(s)");
        System.out.println("Next review    : "
                + card.getNextReviewDate().format(DATE_FORMAT));
        System.out.println("-------------------------------------");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
}
