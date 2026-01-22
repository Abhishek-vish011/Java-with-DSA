import java.util.*;
public class sumFunction{
    public static int additionss(int a, int b){ // parameters or formal parameters
        int sum = a + b;
        System.out.print("Sum is " +sum);
        return 0;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = sc.nextInt();
        System.out.print("Enter a number: ");
        int b = sc.nextInt();
        additionss(a, b); //arguments or actual parameters
    }
}