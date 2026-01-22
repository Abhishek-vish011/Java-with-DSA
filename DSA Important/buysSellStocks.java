
public class buysSellStocks{
  public static int profitStocks(int prices[]){
    int  buyPrice = Integer.MAX_VALUE;
    int maxProfit = 0;
    int profit = 0;
    for(int i=0;i<prices.length;i++){
       if(buyPrice<prices[i]){
        profit = prices[i] -  buyPrice; //Today profit
        maxProfit = Math.max(maxProfit, profit); //global
       }else{
        buyPrice = prices[i];
       }
    }
    return maxProfit;
  }
    public static void main(String arg[]){
        int prices[] = {7, 1, 5, 3, 6, 4};
        System.out.println(profitStocks(prices));
    }
}