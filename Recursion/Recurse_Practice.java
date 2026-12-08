package Recursion;

public class Recurse_Practice {
    public static void main(String[] args) {
        countDown(10);
        countUp(10);

    }
    // Starting with n, prints each integer on a new line until it reaches 0
    // At which point it prints BlastOff!
    // Not using a loop
    public static void countDown(int n){
        // Base case n == 0
        if(n == 0){
            System.out.println("BlastOff");
        }
        else{ //recursive case n>0, so we move towards the base case 
            System.out.println(n);
            countDown(n-1);
        }
    }

    public static void countUp(int n){
        if(n == 0){
            System.out.println("BlastOff");
        }
        else{
            countUp(n - 1);
            System.out.println(n);
        }
    }
    
}
