import java.util.*;
public class countSetbit{
    public static int countElement(int n){
        int count = 0;
        while(n>0){
            if((n & 1) == 1){
               count++;
            }
            n = n>>1;
        }
        return count;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(countElement(n));
    }
}