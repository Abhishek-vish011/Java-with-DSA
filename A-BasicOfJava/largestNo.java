import java.util.*;
public class largestNo{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if(a > b){
            System.out.println("Largest value is: " +a);
        }else{
             System.out.println("Largest value is: " +b);
        }
    }
}