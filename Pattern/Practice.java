import java.util.*;
public class Practice{
    public static void main(String arg[]){
        int a = 5;
        for(int i=1;i<=a;i++){
            for(int j=1;j<=a;j++){
              if((i-j) >= 0){
                System.out.print("*");
              }
              else{
                System.out.print(" ");
              }
            }
            System.out.println();
        }
    }
}