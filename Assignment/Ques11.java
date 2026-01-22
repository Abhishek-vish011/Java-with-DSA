import java.util.*;
public class Ques11{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a week day No: ");
        int num = sc.nextInt();

        switch(num){
            case 1: {
                System.out.println("Sunday");
                break;
            }
            case 2: {
                System.out.println("Monday");
                 break;
            }
            case 3: {
                System.out.println("Tuesday");
                 break;
            }
            case 4: {
                System.out.println("Wednesday");
                 break;
            }
            case 5: {
                System.out.println("Thuresday");
                 break;
            }
            case 6: {
                System.out.println("Friday");
                 break;
            }
            case 7: {
                System.out.println("Saturday");
                 break;
            }
            default : {
                System.out.println("Not any day exist");
            }
        }
    }
}