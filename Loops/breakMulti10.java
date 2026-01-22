import java.util.*;
public class breakMulti10{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Enter a value: ");
            int n = sc.nextInt();
            if(n%10==0){
                break;
            }
            System.out.println(n);
        }while(true);

        System.out.println("I am throw outside");
    }
}