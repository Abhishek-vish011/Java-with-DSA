import java.util.*;
public class palindrome{
    public static boolean isPalindrome(String word){
         int n = word.length();
        for(int i=0;i<word.length()/2;i++){
            if(word.charAt(i)!=word.charAt(n-1-i)){
               return false;
            }
        }
        return true;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any word: ");
        String word = sc.next();
        System.out.print(isPalindrome(word));
    }
}