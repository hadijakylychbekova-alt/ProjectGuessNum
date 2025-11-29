package org.example;

import java.util.Random;

public class Game {
    void StartGame(){
        System.out.println("Game guess the number Started");
        while(true){
            int maxNumber = Difficulty.chooseDifficulty();
            playRound(maxNumber);
            System.out.println("Play one more round(yes/no)");
            String answer = InputUtils.readLine().toLowerCase();
            if (!answer.equals("yes")){
                System.out.println("End");
                break;
            }
        }
    }void playRound(int maxNumber){
        Random random = new Random();
        int secret = random.nextInt(maxNumber)+1;
        int attempts = 0;
        while (true){
            System.out.println("Your answer:");
            int guess = InputUtils.readInt();
            attempts++;
            if (guess > secret){
                System.out.println("Too much!");
            }else if (guess < secret){
                System.out.println("Too low!");
            }else {
                System.out.println("Correct!");
                break;
            }
        }
    }
}



