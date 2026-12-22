abstract class Question {
    String text;
    final int marks;

    Question(String text, int marks) {
        this.text = text;
        this.marks = marks;
    }

    void display() {
        System.out.println("Question: " + text);
        System.out.println("Maximum Marks: " + marks);
    }

    abstract void evaluate(String answer);
}

class MCQ extends Question {
    MCQ(String text, int marks) {
        super(text, marks);
    }

    void evaluate(String answer) {
        if (answer.equals("A"))
            System.out.println("Correct Answer!");
        else
            System.out.println("Wrong Answer!");
    }
}

class Descriptive extends Question {
    Descriptive(String text, int marks) {
        super(text, marks);
    }

    void evaluate(String answer) {
        System.out.println("Descriptive answer submitted for evaluation.");
    }
}
class Abstract3 {
    public static void main(String[] args) {

        MCQ m = new MCQ("Java is a programming language? A/ B", 5);

        Descriptive d = new Descriptive("Explain OOP concepts", 10);

        m.display();
        m.evaluate("A");

        System.out.println();

        d.display();
        d.evaluate("OOP is based on objects and classes.");
    }
}
