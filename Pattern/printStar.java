import java.util.*;
public class printStar{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        for(int i=0; i<n; i++){   // Row
            for(int j=0; j<=i; j++){   // Column
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}