import java.util.*;
public class largestOf3{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if((a>=b) && (a>=c)){
            System.out.println("Largest No is: " +a);
        } else if((b>=a) && (b>=c)){
            System.out.println("Largest No is: " +b);
        }else{
             System.out.println("Largest No is: " +c);
        }
    }
}