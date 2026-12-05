package personalityquiz;

/*
 * Project: Programming-2-Personality-Quiz
 * Author: Nathan Taylor
 * Date: 12/04/2026
 * Description: Stores a question and its multiple choice answers.
 */
public class Question {

    private String questionText;
    private String answerA;
    private String answerB;
    private String answerC;
    private String answerD;

    // Creates an empty question.
    public Question() {
        questionText = "";
        answerA = "";
        answerB = "";
        answerC = "";
        answerD = "";
    }

    // Creates a question with four answer choices.
    public Question(String questionText, String answerA,
            String answerB, String answerC, String answerD) {
        this.questionText = questionText;
        this.answerA = answerA;
        this.answerB = answerB;
        this.answerC = answerC;
        this.answerD = answerD;
    }

    // Returns the question text.
    public String getQuestionText() {
        return questionText;
    }

    // Sets the question text.
    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    // Returns answer A.
    public String getAnswerA() {
        return answerA;
    }

    // Sets answer A.
    public void setAnswerA(String answerA) {
        this.answerA = answerA;
    }

    // Returns answer B.
    public String getAnswerB() {
        return answerB;
    }

    // Sets answer B.
    public void setAnswerB(String answerB) {
        this.answerB = answerB;
    }

    // Returns answer C.
    public String getAnswerC() {
        return answerC;
    }

    // Sets answer C.
    public void setAnswerC(String answerC) {
        this.answerC = answerC;
    }

    // Returns answer D.
    public String getAnswerD() {
        return answerD;
    }

    // Sets answer D.
    public void setAnswerD(String answerD) {
        this.answerD = answerD;
    }
}
