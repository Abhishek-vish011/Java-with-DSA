public class FriendPairing {
    public static int waysOfPairing(int n){
         if(n==1 || n==2){
            return n;
         }
        // Choice
        // Single
        int fnm1 = waysOfPairing(n-1);

        // pair
        int fnm2 = waysOfPairing(n-2);
        int pairWays = (n-1) * fnm2;
        int totalWays = fnm1 + pairWays;
        return totalWays;
    }
    public static void main(String[] args) {
        int n = 4;
        System.out.println(waysOfPairing(n));
    }
    
}
