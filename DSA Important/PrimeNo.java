import java.util.*;
public class PrimeNo{
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         boolean flag = true;

         if(n <= 1){
             flag = false;
         }

         for(int i=2; i<n; i++){
            if(n%i==0){
                flag = false;
            }
         }
         if(flag == true){
            System.out.println(n+" is Prime Number");
         }else{
            System.out.println(n+" not Prime Number");
         }
    }
}