package personalityquiz;
/*
 * Project: Programming-2-Personality-Quiz
 * Author: Nathan Taylor
 * Date: 12/04/2026
 * Description: Main class for the sports personality quiz.
 */


import java.util.Scanner;

public class PersonalityQuiz {

    // Runs the personality quiz
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        QuizResult result = new QuizResult();

        System.out.println("Welcome to the Sports Personality Quiz!");
        System.out.println("Choose the answer that best describes you.");
        System.out.println();

        System.out.println("1. What do you enjoy most?");
        System.out.println("A. Working with a team");
        System.out.println("B. Being creative and active");
        System.out.println("C. Planning and strategy");
        System.out.println("D. Staying active and coordinated");

        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("A")) {
            result.addFootballPoint();
        } else if (answer.equalsIgnoreCase("B")) {
            result.addBasketballPoint();
        } else if (answer.equalsIgnoreCase("C")) {
            result.addBaseballPoint();
        } else if (answer.equalsIgnoreCase("D")) {
            result.addSoccerPoint();
        }

        System.out.println();
        System.out.println("2. Which personality trait describes you best?");
        System.out.println("A. Disciplined");
        System.out.println("B. Adaptable");
        System.out.println("C. Patient");
        System.out.println("D. Persistent");

        answer = input.nextLine();

        if (answer.equalsIgnoreCase("A")) {
            result.addFootballPoint();
        } else if (answer.equalsIgnoreCase("B")) {
            result.addBasketballPoint();
        } else if (answer.equalsIgnoreCase("C")) {
            result.addBaseballPoint();
        } else if (answer.equalsIgnoreCase("D")) {
            result.addSoccerPoint();
        }

        System.out.println();
        System.out.println("Your matching sport is: " + result.getResult());

        input.close();
    }
}

