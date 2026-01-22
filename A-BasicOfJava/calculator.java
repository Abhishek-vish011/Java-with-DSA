import java.util.*;
public class calculator{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a first number: ");
        int a = sc.nextInt();

        System.out.print("Enter a Operator: ");
        char operator = sc.next().charAt(0);

        System.out.print("Enter a second number: ");
        int b = sc.nextInt();

        switch(operator){
            case '+': {
                System.out.println("Addition: " +(a+b));
                break;
            }
            case '-': {
                System.out.println("Subtraction: " +(a-b));
                break;
            }
            case '*': {
                System.out.println("Product: " +(a*b));
                break;
            }
            case '/': {
                System.out.println("Division: " +(a/b));
                break;
            }
            case '%': {
                System.out.println("Modulo: " +(a%b));
                break;
            }
            default :{
                System.out.println("Wrong Operator");
            }
        }
    }
}