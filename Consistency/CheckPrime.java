import java.util.*;
public class CheckPrime{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        boolean flag = true;
        if(n==1){
            flag = true;
        }
        for(int i=2;i<n-1;i++){
            if(n%i==0){
               flag = false;
            }
        }

        if(flag == true){
            System.out.println("Prime number");
        }else{
            System.out.println("Not Prime number");
        }
        sc.close();
    }
}