import java.util.*;
public class palindromeFunc{
        public static int reverseValue(int num){
            int reverse = 0;
            while(num>0){
                int lastDigit = num%10;
                reverse = (reverse*10)+lastDigit;
                num = num/10;
            }
            return reverse;
        }
    public static void palindromeNum(int num){
        if(num == reverseValue(num)){
            System.out.print("Number: "+num+" is Palindrome");
        }else{
            System.out.print("Number: "+num+" Not Palindrome");
        }
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        palindromeNum(num);
    }
}