public class SumOfNum {
    public static int SumNumber(int n){
        if(n==1){
            return 1;
        }
        int fn = SumNumber(n-1);
        int Sum = n + fn;
        return Sum;
    }
    public static void main(String[] args) {
        int n = 10;
        System.out.println(SumNumber(n));
    }
    
}
