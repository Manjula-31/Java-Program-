
abstract class Question {
    String questionText;
    final int maximumMarks;

    Question(String text, int marks) {
        questionText = text;
        maximumMarks = marks;
    }

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }

    abstract void evaluateAnswer(String answer);
}

class MCQQuestion extends Question {

    String correctAnswer;

    MCQQuestion(String text, int marks, String correct) {
        super(text, marks);
        correctAnswer = correct;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct! Marks: " + maximumMarks);
        } else {
            System.out.println("Wrong! Marks: 0");
        }
    }
}

class DescriptiveQuestion extends Question {

    DescriptiveQuestion(String text, int marks) {
        super(text, marks);
    }

    @Override
    void evaluateAnswer(String answer) {
        int score = answer.trim().length() >= 20
                ? maximumMarks : 0;

        System.out.println("Evaluated Marks: " + score);
    }
}

public class OnlineExamination {
    public static void main(String[] args) {

        Question q;

        q = new MCQQuestion("Java is a programming language?", 10, "Yes");
        q.displayQuestion();
        q.evaluateAnswer("Yes");

        System.out.println();

        q = new DescriptiveQuestion("Explain Java inheritance", 20);
        q.displayQuestion();
        q.evaluateAnswer("Inheritance allows one class to acquire another class properties.");
    }
}
