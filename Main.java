import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AdaptiveQuiz quiz = new AdaptiveQuiz();
        int totalScore = 0;

        System.out.println("Welcome to the Adaptive Learning Quiz System!");
        System.out.println("You will be asked 5 questions (MCQ, True/False, Puzzle).");
        System.out.println("-----------------------------------------------------");

        String[] options1 = {"Java", "Python", "C++", "Ruby"};
        quiz.askQuestion(1, options1);
        System.out.print("Enter your answer (number 1-4): ");
        int ans1 = sc.nextInt();
        totalScore += quiz.calculateScore(ans1, 1);
        sc.nextLine();

        String question2 = "The Earth is the third planet from the Sun.";
        quiz.askQuestion(2, question2);
        System.out.print("Enter your answer (true/false): ");
        boolean ans2 = Boolean.parseBoolean(sc.nextLine());
        totalScore += quiz.calculateScore(ans2, true);

        String question3 = "Unscramble the word: 'NITJAVA'";
        String hint3 = "A popular programming language";
        quiz.askQuestion(3, question3, hint3, true);
        System.out.print("Enter your answer: ");
        String ans3 = sc.nextLine();
        totalScore += quiz.calculateScore(ans3, "JAVA");

        String[] options4 = {"Mercury", "Venus", "Mars", "Jupiter"};
        quiz.askQuestion(4, options4);
        System.out.print("Enter your answer (number 1-4): ");
        int ans4 = sc.nextInt();
        totalScore += quiz.calculateScore(ans4, 3);
        sc.nextLine();

        String question5 = "Light travels faster than sound.";
        quiz.askQuestion(5, question5);
        System.out.print("Enter your answer (true/false): ");
        boolean ans5 = Boolean.parseBoolean(sc.nextLine());
        totalScore += quiz.calculateScore(ans5, true);

        System.out.println("-----------------------------------------------------");
        System.out.println("Quiz Completed! Your total score: " + totalScore + "/25");

        sc.close();
    }
}