import java.util.*;
public class factorialFunction{
    public static int factorial(int num){
        int fact = 1;
        for(int i=1; i<=num; i++){
            fact*=i;
        }
        System.out.print("Factorial is: " +fact);
        return 0;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        factorial(num);
    }
}