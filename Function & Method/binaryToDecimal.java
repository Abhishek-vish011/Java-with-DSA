import java.util.*;
public class binaryToDecimal{
    public static void binaryDecimal(int binNum){
        int decimal = 0;
        int lastDigit = 0;
        int power = 0;
       while(binNum>0){
            lastDigit = binNum%10;
            decimal +=  lastDigit * Math.pow(2, power);
            binNum = binNum/10;
            power++;
        }
        System.out.print(decimal);
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        binaryDecimal(n);
    }
}