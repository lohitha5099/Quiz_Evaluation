package QEUtility;


		class QuestionBank {
		    // placeholder class
		}

		class Response {
		    // placeholder class
		}

		public class Student {
		    private String studentID;  // To identify the student

		    public Student(String studentID) {
		        this.studentID = studentID;
		    }

		    public String getStudentID() {
		        return studentID;
		    }

		    public void takeQuiz() {
		        System.out.println("Student " + studentID + " is taking the quiz...");
		    }

		    // Correct parameter type
		    public void receiveQuestionBank(QuestionBank qb) {
		        System.out.println("Question bank received for student " + studentID);
		    }

		    // Correct parameter type
		    public void submitResponse(Response response) {
		        System.out.println("Student " + studentID + " submitted quiz response.");
		    }

		    public static void main(String[] args) {

		        Student s1 = new Student("STU123");

		        s1.takeQuiz();

		        // Passing objects instead of integers
		        s1.receiveQuestionBank(new QuestionBank());
		        s1.submitResponse(new Response());
		    
	}

}
