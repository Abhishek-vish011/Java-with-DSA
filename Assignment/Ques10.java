import java.util.*;
public class Ques10{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Temperature: ");
        double temp = sc.nextDouble();
        if(temp>100){
            System.out.println("You have a fever");
        }else{
            System.out.println("You don't have a fever");
        }
    }
}