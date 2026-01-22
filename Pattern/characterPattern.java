import java.util.*;
public class characterPattern{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        char ch = 'A';
        for(int i=1; i<=num; i++){
            for(int j=1; j<=i; j++){
                System.out.print(ch+ " ");
                ch++;
            }
            System.out.println();
        }
    }
}