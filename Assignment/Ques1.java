import java.util.*;
public class Ques1{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first value: ");
        int a = sc.nextInt();
        System.out.print("Enter second value: ");
        int b = sc.nextInt();
        System.out.print("Enter third value: ");
        int c = sc.nextInt();
        int average = (a + b + c) / 3;
        System.out.println(average);
    }
}