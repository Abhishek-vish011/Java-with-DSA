import java.util.*;
public class switchState{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        switch(number){
            case 1 : {
                System.out.println("Oranges");
                break;
            }
            case 2 :{
            System.out.println("Mango");
             break;
            } 
            case 3 : {
                System.out.println("Banana");
                 break;
            }
            default: {
                System.out.println("We wake up");
            }
        }
    }
}