import java.util.*;
import java.util.Scanner;

class Palindrome{
    void checkStringPalindrome(String s){
        int size = s.length();
        boolean isPalindrome = true;
        for(int i = 0 ; i < size ; i++){
            if(s.charAt(i) != s.charAt(size - i - 1)){
                isPalindrome = false;
            }
        }
        if(isPalindrome){
            System.out.println("The given string is a palindrome");
        }else{
            System.out.println("The given string is not a palindrome");
        }
    }
}

public class PalindromeCheckerApp {
    public static void main(String[] args){
        Palindrome p = new Palindrome();
        Scanner s = new Scanner(System.in);
        String str = s.next();
        p.checkStringPalindrome(str);
    }
}
