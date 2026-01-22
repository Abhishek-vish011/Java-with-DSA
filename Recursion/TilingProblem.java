import java.util.*;
public class TilingProblem {
    // Amazon Ask
    
    public static int tiliesPlacedWays(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        // kaam
        // Vertical choice
        int fnm1 = tiliesPlacedWays(n-1);

        // Horizontal choice
        int fnm2 = tiliesPlacedWays(n-2);

        int totalWays = fnm1 + fnm2;

        return totalWays;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       System.out.println(tiliesPlacedWays(n));
    }
    
}
