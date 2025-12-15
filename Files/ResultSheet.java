package Files;

public class ResultSheet {
	
	    // Variable
	    private String studentID;      // Identifier for the student
	    private int totalMarks = 0;    // Total marks for the student
	    private boolean resultStatus;  // Stores whether answer is correct or not

	    // Constructor
	    public ResultSheet(String studentID) {
	        this.studentID = studentID;
	    }

	    // Method 1: Records whether the answer is correct
	    public void setResult(boolean isCorrect) {
	        this.resultStatus = isCorrect;
	    }

	    // Method 2: Calculates marks based on evaluation
	    public void generateMarks() {
	        if (resultStatus) {
	            totalMarks += 1;   // Add 1 mark for each correct answer
	        }
	        // You can modify this logic based on your marking scheme
	    }

	    // Method 3: Retrieves final result for the student
	    public int getResult() {
	        return totalMarks;
	    }

	    // Getter
	    public String getStudentID() {
	        return studentID;
	    }
	

	public static void main(String[] args) {
		// TODO Auto-generated method student
		    // Create a result sheet for a student
		    ResultSheet rs = new ResultSheet("STU101");

		    // Record whether the answer is correct
		    rs.setResult(true);   // Let's say the student answered correctly

		    // Generate marks based on the answer
		    rs.generateMarks();

		    // Print all details
		    System.out.println("Student ID: " + rs.getStudentID());
		    System.out.println("Total Marks: " + rs.getResult());
		}

	}


