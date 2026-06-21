import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {

        // Scanner object for user input
        Scanner sc = new Scanner(System.in);

        // Questions array
        String[] questions = {

                "1. Which language is used for Android Development ?",
                "2. Which of the following is not a Java feature ?",
                "3. What is the default value of boolean variable ?",
                "4. Which keyword is used to create an object in Java ?",
                "5. Which loop executes at least once ?"
        };

        // Options array
        String[][] options = {

                {"A. Python", "B. Java", "C. C", "D. HTML"},
                {"A. Object-Oriented", "B. Platform-Dependent", "C. Portable", "D. Secure"},
                {"A. null", "B. 0", "C. false", "D. true"},
                {"A. class", "B. object", "C. new", "D. this"},
                {"A. for", "B. while", "C. do-while", "D. foreach"}
        };

        // Correct answers
        char[] answers = {'B', 'B', 'C', 'C', 'C'};

        // Variable to store score
        int score = 0;

        System.out.println("===== QUIZ APPLICATION =====");

        // Loop through all questions
        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            // Display options
            for (String option : options[i]) {
                System.out.println(option);
            }

            // Take answer from user
            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = Character.toUpperCase(sc.next().charAt(0));

            // Check answer
            if (userAnswer == answers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
                System.out.println("Correct Answer is: " + answers[i]);
            }
        }

        // Display final score
        System.out.println("\n===== RESULT =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        // Percentage calculation
        double percentage = (score * 100.0) / questions.length;

        System.out.println("Percentage: " + percentage + "%");

        // Performance message
        if (percentage >= 80) {
            System.out.println("Excellent!");
        } else if (percentage >= 50) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }

        sc.close();
    }
}