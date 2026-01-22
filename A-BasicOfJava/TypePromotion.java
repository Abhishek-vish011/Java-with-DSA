import java.util.*;
public class TypePromotion{
    public static void main(String arg[]){
        char a = 'a';
        char b = 'b';
        System.out.println((int)a);
        System.out.println((int)b);
        System.out.println(b-a);

        int x = 20;
        float y = 23.4f;
        long  c = 34;
        double d = 56;
        double ans = x + y + c + d;
        System.out.println(ans);
    }
}