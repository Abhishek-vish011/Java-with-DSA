import java.util.*;
public class sumOfNaturalNum{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int count = 0;
        int sum = 0;
        while(count <= num){
            sum+=count;
            count++;
        }
        System.out.println("Sum of " +num+ " natural number is: " +sum);
    }
}