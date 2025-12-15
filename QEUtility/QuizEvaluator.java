package QEUtility;

import java.util.*;
import Model.Question;

public class QuizEvaluator {

    private String questionsPath;
    private String responsesPath;
    private String reportPath;

    private boolean negativeScoring;   // NEW FLAG

    private List<Question> questions = new ArrayList<>();
    private Map<String, Map<String, String>> responses = new HashMap<>();
    private Map<String, Double> scores = new LinkedHashMap<>();

    QuizEvaluator evaluator = new QuizEvaluator("questions.csv", "responses.csv", "report.txt",true);
    public QuizEvaluator(String qPath, String rPath, String report, boolean negativeScoring) {
        this.questionsPath = qPath;
        this.responsesPath = rPath;
        this.reportPath = report;
        this.negativeScoring = negativeScoring;
    }

    public void loadQuestions() throws Exception {
    	    QuestionReader reader = new QuestionReader(questionsPath);
        questions = new QuestionReader(questionsPath).readQuestions();
        System.out.println("Loaded " + questions.size() + " questions.");
    }

    public void loadResponses() throws Exception {
    	    ResponseReader reader = new ResponseReader(responsesPath);
    	    responses = new ResponseReader(responsesPath).readResponses();
        System.out.println("Loaded responses for " + responses.size() + " students.");
    }

    public void evaluateAll() {
        for (var student : responses.entrySet()) {
            String sid = student.getKey();
            double total = 0;

            for (Question q : questions) {
                String resp = student.getValue().getOrDefault(q.getQuestionId(), "");
                String correct = q.getCorrectAnswer();
                int marks = q.getMarks();

                // ⭐ REPLACED STRATEGY WITH SIMPLE LOGIC
                if (resp.equalsIgnoreCase(correct)) {
                    total += marks;
                } else {
                    if (negativeScoring && !resp.isBlank()) {
                        total -= 0.25 * marks;
                    }
                }
            }
            scores.put(sid, total);
        }

        System.out.println("Evaluation done for " + scores.size() + " students.");
    }

    public void exportResults() throws Exception {
        new ReportWriter(reportPath).writeReport(scores);
        System.out.println("Report exported to " + reportPath);
    }

    public Map<String, Double> getScores() { 
       	return scores;
  }
}

