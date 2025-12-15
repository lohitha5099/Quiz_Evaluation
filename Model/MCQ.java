package Model;

	public class MCQ extends Question {

	    public MCQ(String id, String text, String[] options, String correctAnswer, int marks) {
	        this.questionId = id;
	        this.text = text;
	        this.options = options;
	        this.correctAnswer = correctAnswer;
	        this.marks = marks;
	    }
	 
	 @Override
	 public int evaluate(String response) {
	     if (response == null || response.isBlank()) {
	         return 0;
	     }

	     if (response.equalsIgnoreCase(getCorrectAnswer())) {
	         return getMarks();
	     } else {
	         return 0;
	     }
	 }

	}