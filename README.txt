SPACED-REPETITION FLASHCARD APP
Roll No. 17 | Java OOP Assignment 4

REQUIREMENTS
- JDK 8 or later
- Windows, macOS or Linux terminal

HOW TO RUN
1. Extract this folder.
2. Open a terminal in the FlashcardApp folder.
3. Compile:
       javac *.java
4. Run:
       java Main

FEATURES
1. Add question-and-answer flashcards.
2. View all saved flashcards.
3. Review cards that are due today.
4. Rate recall as Hard, Good or Easy.
5. Calculate the next review date automatically.
6. View simple progress statistics.
7. Save cards between runs using a local data file.

REVIEW SCHEDULE
First review:
- Hard: 1 day
- Good: 3 days
- Easy: 7 days

Later reviews:
- Hard: approximately 1.2 times the previous interval
- Good: 2 times the previous interval
- Easy: 3 times the previous interval

DATA
The program creates flashcards.dat in the same folder when it saves.
Do not delete this file if you want to keep your saved flashcards.

OOP CONCEPTS
- Encapsulation: Flashcard fields are private.
- Classes and objects: Flashcard, managers and storage classes.
- Abstraction: ReviewManager calculates intervals; StorageManager handles saving.
- Collections: ArrayList stores flashcards.

NOTE
This is a learning project with a simplified spaced-repetition schedule.
