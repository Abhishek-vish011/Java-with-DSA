import java.util.*;
public class productFunction{
    public static int multiplication(int a, int b){
        int product = a * b;
        return product;
    }
    public static int multiplication(int a, int b, int c){
        int product = a * b *c;
        return product;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print("Enter a number: ");
        int b = sc.nextInt();
        int product = multiplication(a, b);
        int product1 = multiplication(a, b, 4);
        System.out.print(product);
        System.out.println(product1);
    }
}