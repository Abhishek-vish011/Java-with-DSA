import java.util.*;
public class oddOrEven{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num%2==0){
            System.out.println("Even number");
        }else{
             System.out.println("odd number");
        }
    }
}