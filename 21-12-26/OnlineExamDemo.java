
abstract class Question {

    String questionText;
    final int marks;


    Question(String questionText, int marks) {
        this.questionText = questionText;
        this.marks = marks;
    }

  
    abstract void evaluateAnswer(String answer);


    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + marks);
    }
}


class MCQQuestion extends Question {

    String correctAnswer;

    MCQQuestion(String questionText, int marks, String correctAnswer) {
        super(questionText, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Obtained: " + marks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Obtained: 0");
        }
    }
}


class DescriptiveQuestion extends Question {

    String expectedKeyword;

    DescriptiveQuestion(String questionText, int marks,
                        String expectedKeyword) {
        super(questionText, marks);
        this.expectedKeyword = expectedKeyword;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.toLowerCase().contains(
                expectedKeyword.toLowerCase())) {
            System.out.println("Answer contains the expected keyword.");
            System.out.println("Marks Obtained: " + marks);
        } else {
            System.out.println("Answer needs improvement.");
            System.out.println("Marks Obtained: 0");
        }
    }
}


class OnlineExamDemo {

    public static void main(String[] args) {

        
        MCQQuestion mcq = new MCQQuestion(
                "Which language is platform independent?",
                5,
                "Java"
        );

        
        DescriptiveQuestion descriptive = new DescriptiveQuestion(
                "Explain the features of Java.",
                10,
                "object-oriented"
        );

        System.out.println("===== MULTIPLE CHOICE QUESTION =====");

        mcq.displayQuestion();
        System.out.println("Student Answer: Java");
        mcq.evaluateAnswer("Java");

        System.out.println();

        System.out.println("===== DESCRIPTIVE QUESTION =====");

        descriptive.displayQuestion();
        System.out.println("Student Answer: Java is an object-oriented language.");
        descriptive.evaluateAnswer(
                "Java is an object-oriented language."
        );
    }
}
