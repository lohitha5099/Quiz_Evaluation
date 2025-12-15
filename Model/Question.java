package Model;
public abstract class Question {
    protected String questionId;
    protected String text;
    protected String[] options;
    protected String correctAnswer;
    protected int marks;

    public Question() {}

    public String getQuestionId() { 
       	return questionId; 
    	}
    public String getText() { 
    	   return text;
    	}
    public String[] getOptions() { 
      	return options; 
    	}
    public String getCorrectAnswer() { 
    	  return correctAnswer; 
    	}
    public int getMarks() { 
        	return marks; 
    	}

    public abstract int evaluate(String response);
}
