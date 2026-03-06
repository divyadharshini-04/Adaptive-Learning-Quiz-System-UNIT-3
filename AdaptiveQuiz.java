import java.util.*;

public class AdaptiveQuiz {

    void askQuestion(int questionNumber, String[] options) {
        System.out.println("Q" + questionNumber + ": Choose the correct option:");
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    void askQuestion(int questionNumber, String questionText) {
        System.out.println("Q" + questionNumber + ": " + questionText);
    }

    void askQuestion(int questionNumber, String questionText, String hint, boolean showHint) {
        System.out.println("Q" + questionNumber + ": " + questionText);
        if (showHint) {
            System.out.println("Hint: " + hint);
        }
    }

    int calculateScore(int userAnswer, int correctAnswer) {
        return (userAnswer == correctAnswer) ? 5 : 0;
    }

    int calculateScore(boolean userAnswer, boolean correctAnswer) {
        return (userAnswer == correctAnswer) ? 5 : 0;
    }

    int calculateScore(String userAnswer, String correctAnswer) {
        return userAnswer.equalsIgnoreCase(correctAnswer) ? 5 : 0;
    }
}