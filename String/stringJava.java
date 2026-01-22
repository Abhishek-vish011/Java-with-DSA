import java.util.*;
public class stringJava{
    public static void printLetter(String fullName){
        for(int i=0;i<fullName.length();i++){
            System.out.print(fullName.charAt(i)+" ");
        }
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        char ch[] = {'a', 'b', 'c'};
        String str = "abcd";
        String str1 = new String("Hello");

        // System.out.print("Enter a name: ");
        // String name = sc.next();
        // System.out.println(name);
        System.out.print("Enter a name: ");
        String fullName = sc.nextLine();
        System.out.println(fullName);
        System.out.println(fullName.length());
        printLetter(fullName);
    }
}