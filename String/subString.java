import java.util.*;
public class subString{
    public static void printString(String S1, int si, int ei){
       String subStr = "";
       for(int i=si;i<ei;i++){
        subStr+=S1.charAt(i);
       }
       System.out.println(subStr);
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        String S1 = sc.next();
        System.out.println(S1.substring(0, 5));
        int si = sc.nextInt();
        int ei = sc.nextInt();
        printString(S1,si,ei);
    }
}