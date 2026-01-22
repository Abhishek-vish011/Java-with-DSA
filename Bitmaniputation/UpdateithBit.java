import java.util.*;
public class UpdateithBit{

     public static int setBitElement(int n, int i){
        int bitMask = 1<<i;
        return n | bitMask;
    }
    public static int clearBitElement(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static int UpdateithBits(int n, int i, int newBit){
        // if(newBit == 0){
        //     return clearBitElement(n, i);
        // }else{
        //     return setBitElement(n, i);
        // }

        n = clearBitElement(n, i);
        int bitMark = newBit<<i;
        return n|bitMark;

    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = sc.nextInt();
        int newBit = sc.nextInt();
        System.out.println(UpdateithBits(n,i, newBit));
    }
}