import java.util.*;
public class examResult{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a student marks: ");
        int mark = sc.nextInt();
        if(mark >= 33){
            System.out.println("Student pass");
        }else{
            System.out.println("Student fail");
        }

        String type = (mark >= 33) ? "Pass" : "Fail";
        System.out.println(type);
    }
}