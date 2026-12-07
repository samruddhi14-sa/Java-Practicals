
import java.util.Scanner;

// Custom Exception
class InvalidAnswerException extends Exception {

    InvalidAnswerException(String message) {
        super(message);
    }
}

// Base Class
abstract class Question {

    String question;

    Question(String question) {
        this.question = question;
    }

    abstract void displayQuestion();

    abstract boolean checkAnswer(String answer)
            throws InvalidAnswerException;
}

// MCQ Question
class MCQQuestion extends Question {

    String correctAnswer;

    MCQQuestion(String question, String correctAnswer) {
        super(question);
        this.correctAnswer = correctAnswer;
    }

    void displayQuestion() {

        System.out.println(question);
        System.out.println("A. Java");
        System.out.println("B. Python");
        System.out.println("C. C++");
        System.out.println("D. HTML");
    }

    boolean checkAnswer(String answer)
            throws InvalidAnswerException {

        answer = answer.toUpperCase();

        if (!answer.matches("[A-D]")) {
            throw new InvalidAnswerException(
                    "Invalid option! Enter A, B, C or D."
            );
        }

        return answer.equals(correctAnswer);
    }
}

// True/False Question
class TrueFalseQuestion extends Question {

    String correctAnswer;

    TrueFalseQuestion(String question, String correctAnswer) {
        super(question);
        this.correctAnswer = correctAnswer;
    }

    void displayQuestion() {

        System.out.println(question);
        System.out.println("True or False?");
    }

    boolean checkAnswer(String answer)
            throws InvalidAnswerException {

        answer = answer.toLowerCase();

        if (!answer.equals("true")
                && !answer.equals("false")
                && !answer.equals("t")
                && !answer.equals("f")) {

            throw new InvalidAnswerException(
                    "Invalid input! Enter True or False."
            );
        }

        if (answer.equals("t")) {
            answer = "true";
        }

        if (answer.equals("f")) {
            answer = "false";
        }

        return answer.equals(correctAnswer);
    }
}

// Main Class
class OnlineExam {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question questions[] = {

            new MCQQuestion(
                    "1. Which language is used for Java programming?",
                    "A"
            ),

            new TrueFalseQuestion(
                    "2. Java supports inheritance.",
                    "true"
            ),

            new MCQQuestion(
                    "3. Which language is used for web page structure?",
                    "D"
            ),

            new TrueFalseQuestion(
                    "4. Java is platform independent.",
                    "true"
            )
        };

        int score = 0;

        System.out.println("================================");
        System.out.println("     ONLINE EXAMINATION SYSTEM");
        System.out.println("================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome " + name);
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Each question carries 1 mark.");

        for (Question q : questions) {

            System.out.println("\n----------------------------");

            // Polymorphism
            q.displayQuestion();

            boolean valid = false;

            while (!valid) {

                System.out.print("Enter your answer: ");
                String answer = sc.nextLine();

                try {

                    if (q.checkAnswer(answer)) {

                        System.out.println("Correct Answer!");
                        score++;

                    } else {

                        System.out.println("Wrong Answer!");
                    }

                    valid = true;

                } catch (InvalidAnswerException e) {

                    System.out.println(e.getMessage());
                    System.out.println("Please try again.");
                }
            }
        }

        System.out.println("\n================================");
        System.out.println("         EXAM RESULT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: "
                + (questions.length - score));

        System.out.println("Final Score: "
                + score + "/" + questions.length);

        System.out.println("Percentage: "
                + (score * 100.0 / questions.length) + "%");

        System.out.println("================================");
        System.out.println("       EXAM COMPLETED!");
        System.out.println("================================");

        sc.close();
    }
}
