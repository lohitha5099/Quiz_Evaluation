package Files;
import java.util.*;

public class QuestionBank {

    private String questionID;          
    private List<String> questions;     

    public QuestionBank(String questionID) {
        this.questionID = questionID;
        this.questions = new ArrayList<>();
    }

    // setQuestions(): Adds or updates questions in the bank
    public void setQuestions(List<String> newQuestions) {
        System.out.println("Updating Question Bank...");
        this.questions.clear();           // Remove old questions
        this.questions.addAll(newQuestions); // Add new ones
    }

    // getQuestions(): Retrieves all questions
    public List<String> getQuestions() {
        System.out.println("Retrieving Questions...");
        return questions;
    }

    // Optional: Display all questions
    public void displayQuestions() {
        System.out.println("\n--- Question Bank (" + questionID + ") ---");
        for (String q : questions) {
            System.out.println(q);
        }
    }

    public static void main(String[] args) {

        // Create QuestionBank object
        QuestionBank qb = new QuestionBank("QB001");

        // Add questions
        qb.setQuestions(Arrays.asList(
            "Q1: What is Java?",
            "Q2: What is OOP?",
            "Q3: What is Polymorphism?"
        ));

        // Retrieve questions
        

        // Display (optional helper method)
        qb.displayQuestions();
    }
}


	