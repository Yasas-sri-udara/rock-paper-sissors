import java.util.Random;

public class RockPaperScissors {

    public static String rockPaper(String userChoice){

        String[] choices = {"ROCK" ,"PAPER","SCISSORS"};
        int [][] winConditions = {{1},{2},{0}};
        int computerGuess;
        userChoice = userChoice.toUpperCase();

        Random random = new Random();

        computerGuess = random.nextInt(0,3);

        System.out.println("computer chois is "+choices[computerGuess]);
        System.out.println("user choise is "+ userChoice);

        if(userChoice.equals(choices[computerGuess])){
            return "**************** Tied! ******************";
        }

        for(int i=0 ; i < choices.length; i++){
            if(userChoice.equals(choices[i])){
                for(int win : winConditions[i]){

                }
            }
        }





        return "YOU loose";

    }




}
