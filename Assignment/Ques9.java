import java.util.*;
public class Ques9{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        if(a>0){
            System.out.println("Positive Number");
        }else{
            System.out.println("Negative Number");
        }
    }
}