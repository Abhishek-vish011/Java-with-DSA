import java.util.*;
public class Checkoutput{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        String str = "Abhishek";
        String str1 = "AtulShake";
        String str2 = "Abhishek";
        System.out.println(str.equals(str1)+" "+str.equals(str2));

        String strr = "Abhishek".replace("shek","");
        System.out.print(strr);
    }
}