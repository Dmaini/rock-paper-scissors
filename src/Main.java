import java.util.Scanner;
import java.util.Random;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("WELCOME TO THE ROCK, PAPER, SCISSOR GAME");
        System.out.println("choose which one u want to choose 0 is rock, 1 is paper , 2 is scissor");
        int userip= sc.nextInt();

        Random rc = new Random();
        int computerip= rc.nextInt(3);

        if(userip==computerip){
            System.out.println(" the game is draw");
        }
        else if(userip==0 && computerip==2 || userip==1&&computerip==0 || userip==2&&computerip==1){
            System.out.println("congratulations you won....enjoy and i need party");
        }
        else {
            System.out.println("you loose...dont worry man it happans try again");
        }
        if (computerip==0){
            System.out.println("computer chooses ROCK");
        }
        else if (computerip==1){
            System.out.println("computer chooses PAPER");
        } else if (computerip==2) {
            System.out.println("computer chooses SCISSORS");
        }

    }
}