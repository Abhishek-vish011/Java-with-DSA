import java.util.Scanner;
import java.util.Arrays;

public class Arithmetic{
    public static void main(String[] args){
        // Arithmeic Operator
  Scanner sc = new Scanner(System.in);

//   System.out.println("String:");
//   String name = sc.next();
//   String name = sc.nextLine();
//   System.out.println(name);


  System.out.println("Word:");
  char letter = sc.next().charAt(0);
  System.out.println(letter);

        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int sum = a + b;
        // int diff = a - b;
        // int product = a * b;
        // int division = a / b;
        // int modu = a % b;
        // System.out.println(sum);
        // System.out.println(diff);
        // System.out.println(product);
        // System.out.println(division);
        // System.out.println(modu);
        int x = 10;
        int x1 = x++;
        int y = ++x;
        System.out.println(x1);
        System.out.println(y);

        // Relation Operator (==, !=, >, <, >=, <=);
        // logical Operator (&&, ||, !);
        // // Assignment Operator (= , +=, -=, *=, /=)
        // // Unary Operator (++a, a++, --b, b--)

        // // function Maths
        // System.out.println(Math.max(a, b));
        // System.out.println(Math.min(a, b));

        // // function random
        // System.out.println((int)(Math.random()*100));

    }
}