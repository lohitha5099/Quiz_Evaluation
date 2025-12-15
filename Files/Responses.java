package Files;
public class Responses {

    // Variables
    private String studentID;   // Identifier for the student who submitted the response
    private String questionID;  // Identifier for the question being answered

    // Constructor
    public Responses(String studentID, String questionID) {
        this.studentID = studentID;
        this.questionID = questionID;
    }

    // Getter for studentID
    public String getStudentID() {
        return studentID;
    }

    // Getter for questionID
    public String getQuestionID() {
        return questionID;
    }

    // Methods
    // Retrieves student-submitted answers
    public String getAnswers() {
        // For now returning a sample text (you can later replace with real logic)
        return "Student's submitted answer will be returned from here.";
    }
    
    public static void main(String[] args) {
        Responses r = new Responses("S101", "Q55");

        System.out.println("Student ID: " + r.getStudentID());
        System.out.println("Question ID: " + r.getQuestionID());
        System.out.println("Answer: " + r.getAnswers());
    }

}
