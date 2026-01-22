import java.util.*;
public class binomialCoefficient{
     public static int factorial(int num){
        int fact = 1;
        for(int i=1; i<=num; i++){
            fact*=i;
        }
        return fact;
    }
    public static int binCoeff(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nr = factorial(n-r);
        int binomial = fact_n / (fact_r * fact_nr);
        return binomial;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter a number: ");
        int r = sc.nextInt();
        System.out.print(binCoeff(n, r));
    }
}