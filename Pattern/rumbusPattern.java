import java.util.*;
public class rumbusPattern{
    public static void rumbusStarPattern(int x){
        for(int i=1;i<=x;i++){
            for(int j=1;j<=x-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=x;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int x = sc.nextInt();
        rumbusStarPattern(x);
    }
}