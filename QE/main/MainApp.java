package QE.main;
import java.util.Scanner;
import QEUtility.*;

import QEUtility.QuizEvaluator;
public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        QuizEvaluator evaluator = new QuizEvaluator("questions.txt", null, null, false);

        while (true) {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Load Questions");
            System.out.println("2. Load Responses");
            System.out.println("3. Evaluate All");
            System.out.println("4. Export Results");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String op = sc.nextLine();

            switch (op) {

                case "1":
                    evaluator.loadQuestions();
                    break;

                case "2":
                    evaluator.loadResponses();
                    break;

                case "3":
                    evaluator.evaluateAll();
                    break;
                    
                    case "4":
                    evaluator.exportResults();
                    break;

                case "5":
                    System.out.println("Exiting program...");
                    sc.close();
                    return;   // VERY IMPORTANT to exit loop

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}