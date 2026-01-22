import java.util.*;
public class printHello{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int value = sc.nextInt();
        int counter = 0;
        while(counter < value){
            System.out.println("Hello world!");
            counter++;
        }
        System.out.println("Complete My task");
    }
}