import java.util.*;
public class decimalToBinary{
    public static void decimalBinary(int dec){
        int binary = 0;
        int pow = 0;
        while(dec>0){
            int digit = dec%2;
            binary = binary+(digit*(int)Math.pow(10, pow));
            pow++;
            dec = dec/2;
        }
        System.out.print(binary);
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        decimalBinary(num);
    }
}