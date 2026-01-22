import java.util.*;
public class dataTypeFunction{
    public static int multiplication(int a, int b){
        int product = a * b;
        return product;
    }
    public static float multiplication(float a, float b, float c){
        float product = a * b *c;
        return product;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print("Enter a number: ");
        int b = sc.nextInt();
        int product = multiplication(a, b);
        float product1 = multiplication(22.3f, 33.4f, 44.9f);
        System.out.println(product);
        System.out.println(product1);
    }
}