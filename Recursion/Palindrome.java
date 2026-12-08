package Recursion;

public class Palindrome {
    public static void main(String[] args){
         public static boolean isPalindrome(String str){
            if(str.length() <= 1){
                return true;
            }
            else if(str.substring(0,1).equals(str.substring(str.length() - 1))){
                return isPalindrome(str.substring(1,str.length() - 1));
            }else{
                return false;
            }
         }
    }

    System.out.println(isPalindrome("dad"));
    System.out.println(isPalindrome("racecar"));
}
