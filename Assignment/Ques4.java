import java.util.*;
public class Ques4{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        float pencil = sc.nextFloat();
        float pen = sc.nextFloat();
        float eraser = sc.nextFloat();
        float totalbill = pencil + pen + eraser;
        float newTotal = totalbill + (0.18f * totalbill);
        System.out.println("GST price of 18% :" +newTotal);
        System.out.println("Bill price :" +totalbill);
    }
}