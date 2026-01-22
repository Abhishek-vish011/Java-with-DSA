public class Factorial {
    public static int factorialnum(int n){
        if(n==0){
            return 1;
        }
        int fn = factorialnum(n-1);
        int fact = n * fn;
       return fact;
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(factorialnum(n));
    }
    
}
