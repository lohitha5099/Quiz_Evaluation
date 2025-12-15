package QE.Exception;


	

	public class InvalidResponse extends Exception {

		  public InvalidResponse(String message) {
		        super(message);
		    }
		  public InvalidResponse(String message, Throwable cause) {
		        super(message, cause);
		  }

		  
		  
		public static void main(String[] args) throws InvalidResponse{
			// TODO Auto-generated method stub
			String studentAnswer = null;                 //example
			try{
			if(studentAnswer == null || studentAnswer.isBlank())
			{
				throw new InvalidResponse("Student Answer is missing or blank!");
			}
			else 
			{
			    System.out.println("ValidResponse:" +studentAnswer);
			}}
			catch(InvalidResponse e){
				System.out.println(e.toString());
				
			  }
		    
	   }
		
	}

