import java.util.*;
public class primeNumber{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n == 2){
             System.out.print( n+" Prime Number");
        }else{
        boolean isPrime = true;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
               isPrime = false;
               break;
            }
        }
        if(isPrime==true){
            System.out.print( n+" Prime Number");
        }else{
             System.out.print(n+" Not Prime Number");
        }
        }
    }
}