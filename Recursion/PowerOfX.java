public class PowerOfX {
    public static int optimizedPower(int x, int n){
         if(n == 0){
            return 1;
         }

         int halfPower = optimizedPower(x, n/2);
         int halfPowerSq = halfPower * halfPower;

         if(n % 2 != 0){
            halfPowerSq = x * halfPowerSq;
         }
         return halfPowerSq;
    }
    public static int printpower(int x, int n){
        if(n == 0){
            return 1;
        }
        int result = x * printpower(x, n-1);
        return result;
    }
    public static void main(String[] args) {
        int x = 2;
        int n = 10;
        System.out.println(printpower(x, n));
        System.out.println(optimizedPower(x, n));
    }
    
}
