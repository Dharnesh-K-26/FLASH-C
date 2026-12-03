import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FlashcardManager {
    private final ArrayList<Flashcard> cards;
    private final StorageManager storage;
    private int nextId;

    public FlashcardManager() {
        storage = new StorageManager();
        cards = storage.load();
        nextId = 1;
        for (Flashcard card : cards) {
            if (card.getId() >= nextId) {
                nextId = card.getId() + 1;
            }
        }
    }

    public Flashcard addCard(String question, String answer) {
        Flashcard card = new Flashcard(nextId++, question, answer);
        cards.add(card);
        save();
        return card;
    }

    public List<Flashcard> getAllCards() {
        return new ArrayList<>(cards);
    }

    public List<Flashcard> getDueCards() {
        ArrayList<Flashcard> due = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (Flashcard card : cards) {
            if (!card.getNextReviewDate().isAfter(today)) {
                due.add(card);
            }
        }
        due.sort(Comparator.comparing(Flashcard::getNextReviewDate));
        return due;
    }

    public Flashcard findById(int id) {
        for (Flashcard card : cards) {
            if (card.getId() == id) return card;
        }
        return null;
    }

    public void save() {
        storage.save(cards);
    }

    public int getTotalCount() {
        return cards.size();
    }

    public int getDueCount() {
        return getDueCards().size();
    }
}
