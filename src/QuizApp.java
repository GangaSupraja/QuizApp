
import java.util.*;

class Question {
    String questionText;
    List<String> options;
    int correctAnswer; // index (1-based) of correct option

    public Question(String questionText, List<String> options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Create quiz questions
        List<Question> questions = new ArrayList<>();
        questions.add(new Question(
                "What is the capital of India?",
                Arrays.asList("1. New Delhi", "2. Punjab", "3. Hyderabad", "4. Amaravathi"),
                1
        ));
        questions.add(new Question(
                "Which language is used for Android app development?",
                Arrays.asList("1. Java", "2. Swift", "3. C#", "4. Ruby"),
                1
        ));
        questions.add(new Question(
                "Who developed the theory of relativity?",
                Arrays.asList("1. Newton", "2. Einstein", "3. Galileo", "4. Tesla"),
                2
        ));

        System.out.println("=== Welcome to the Quiz App ===");
        int score = 0;

        // Ask each question
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.questionText);
            for (String opt : q.options) {
                System.out.println(opt);
            }

            System.out.print("Your answer (1-4): ");
            int userAnswer = scanner.nextInt();

            if (q.checkAnswer(userAnswer)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer was option " + q.correctAnswer);
            }
        }

        // Show final score
        System.out.println("\n=== Quiz Finished ===");
        System.out.println("Your Score: " + score + " out of " + questions.size());

        scanner.close();
    }
}