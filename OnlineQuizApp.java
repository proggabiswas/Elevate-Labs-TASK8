import java.util.*;

class Question {
    String questionText;
    String[] options;
    int correctAnswerIndex;

    public Question(String questionText, String[] options, int correctAnswerIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public void displayQuestion() {
        System.out.println(questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public boolean isCorrect(int userChoice) {
        return userChoice == correctAnswerIndex;
    }
}

public class OnlineQuizApp{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Quiz questions
        List<Question> quiz = Arrays.asList(
            new Question("Which language is known as the mother of all programming languages?",
                         new String[]{"Java", "C", "Python", "Assembly"}, 2),
            new Question("Which planet is known as the Red Planet?",
                         new String[]{"Venus", "Mars", "Jupiter", "Saturn"}, 2),
            new Question("What is the capital of Australia?",
                         new String[]{"Sydney", "Melbourne", "Canberra", "Perth"}, 3),
            new Question("Who developed the theory of relativity?",
                         new String[]{"Newton", "Einstein", "Tesla", "Edison"}, 2),
            new Question("Which is the largest ocean in the world?",
                         new String[]{"Atlantic", "Pacific", "Indian", "Arctic"}, 2)
        );

        // Randomize questions
        Collections.shuffle(quiz);

        int score = 0;
        int totalQuestions = quiz.size();
        int timeLimit = 10; // seconds per question

        System.out.println("=== Welcome to the Upgraded Online Quiz App ===\n");
        System.out.println("You have " + timeLimit + " seconds per question. Let's start!\n");

        for (Question q : quiz) {
            q.displayQuestion();

            long startTime = System.currentTimeMillis();
            int answer = -1;

            // Timer logic
            while ((System.currentTimeMillis() - startTime) / 1000 < timeLimit) {
                if (sc.hasNextInt()) {
                    answer = sc.nextInt();
                    break;
                }
            }

            if (answer == -1) {
                System.out.println("Time's up! Moving to the next question.\n");
                continue;
            }

            if (q.isCorrect(answer)) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer was: " + q.options[q.correctAnswerIndex - 1] + "\n");
            }
        }

        // Calculate percentage & grade
        double percentage = (score * 100.0) / totalQuestions;
        String grade;
        if (percentage >= 80) grade = "A";
        else if (percentage >= 60) grade = "B";
        else if (percentage >= 40) grade = "C";
        else grade = "F";

        System.out.println("=== Quiz Finished! ===");
        System.out.println("Your Score: " + score + " / " + totalQuestions);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
