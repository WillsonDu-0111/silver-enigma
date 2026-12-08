package NumberGuesser;

import java.util.Scanner;

public class NumberGuesser {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a minimum number: ");
    int min = input.nextInt();

    System.out.println("Enter a maximum number");
    int max = input.nextInt();

    System.out.println("Think of a secret number in that range.");
    int guesses = playerInteractive(min, max);
    System.out.println("Total Guesses: " + guesses);

    input.close();
    }

public static int playerInteractive(int low, int high){
    if(low>high){
        System.out.println("Invalid range. Please try again.");
        return 0;
    }
    int mid = (low + high) / 2;
    System.out.println("Is your number " + mid + "? (yes/no)");
    System.out.println("Enter H for higher, L for lower, or C for correct.");
    Scanner input = new Scanner(System.in);
    String response = input.nextLine();

    if(response.equalsIgnoreCase("C")){
        System.out.println("I guessed your number!");
        return 1;
    }  else if(response.equalsIgnoreCase("H")){
        return 1 + playerInteractive(mid + 1, high);
    } else if(response.equalsIgnoreCase("L")){
        return 1 + playerInteractive(low, mid - 1);
    } else {
        System.out.println("Invalid input. Please try again.");
        return playerInteractive(low, high);
    }
}
}
