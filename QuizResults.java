package personalityquiz;
/*
 * Project: Programming-2-Personality-Quiz
 * Author: Nathan Taylor
 * Date: 12/04/2026
 * Description: Determines which sport best matches the user's answers.
 */


public class QuizResult {

    private int footballScore;
    private int basketballScore;
    private int baseballScore;
    private int soccerScore;

    // Creates a new quiz result with all scores set to zero
    public QuizResult() {
        footballScore = 0;
        basketballScore = 0;
        baseballScore = 0;
        soccerScore = 0;
    }

    // Adds one point to the football score
    public void addFootballPoint() {
        footballScore++;
    }

    // Adds one point to the basketball score
    public void addBasketballPoint() {
        basketballScore++;
    }

    // Adds one point to the baseball score
    public void addBaseballPoint() {
        baseballScore++;
    }

    // Adds one point to the soccer score
    public void addSoccerPoint() {
        soccerScore++;
    }

    // Returns the sport with the highest score
    public String getResult() {
        if (footballScore >= basketballScore
                && footballScore >= baseballScore
                && footballScore >= soccerScore) {
            return "Football";
        } else if (basketballScore >= baseballScore
                && basketballScore >= soccerScore) {
            return "Basketball";
        } else if (baseballScore >= soccerScore) {
            return "Baseball";
        } else {
            return "Soccer";
        }
    }

    // Returns the football score
    public int getFootballScore() {
        return footballScore;
    }

    // Returns the basketball score
    public int getBasketballScore() {
        return basketballScore;
    }

    // Returns the baseball score
    public int getBaseballScore() {
        return baseballScore;
    }

    // Returns the soccer score
    public int getSoccerScore() {
        return soccerScore;
    }
}
