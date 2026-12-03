import java.io.*;
import java.util.ArrayList;

public class StorageManager {
    private static final String FILE_NAME = "flashcards.dat";

    @SuppressWarnings("unchecked")
    public ArrayList<Flashcard> load() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(file))) {
            return (ArrayList<Flashcard>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load saved cards: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void save(ArrayList<Flashcard> cards) {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(FILE_NAME))) {
            output.writeObject(cards);
        } catch (IOException e) {
            System.out.println("Could not save cards: " + e.getMessage());
        }
    }
}
