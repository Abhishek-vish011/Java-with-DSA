import java.util.*;
public class stockProfit{
    public static int profitToSell(int prices[]){
        int buy = prices[0];
        int profit = 0;
        for(int i=1;i<prices.length;i++){
            if(buy < prices[i]){
                profit = Math.max(prices[i]-buy, profit);
           }else{
            buy = prices[i];
           }
        }
      return profit;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int prices[] = new int[n];
        for(int i=0;i<prices.length;i++){
            prices[i] = sc.nextInt();
        }
        System.out.println(profitToSell(prices));
    }
}