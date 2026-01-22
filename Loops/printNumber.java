import java.util.*;
public class printNumber{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int count = 1;
        while(count <= num){
            System.out.print(count +" ");
            count++;
        }
        System.out.println();
    }
}