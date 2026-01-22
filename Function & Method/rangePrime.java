import java.util.*;
public class rangePrime{
    public static boolean isPrime(int a){
        if(a == 2){
            return true;
        }
        for(int i=2; i<=Math.sqrt(a); i++){
            if(a%i == 0){
                return false;
            }
        }
        return true;
    }
    public static void primeInRagne(int n){
        for(int i=2; i<=n; i++){
            if(isPrime(i)){
                System.out.print(i+" ");
            }
        }
        System.out.println();
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        primeInRagne(n);
    }
}