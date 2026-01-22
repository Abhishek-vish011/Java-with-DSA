import java.util.*;
public class stringEqual{
    public static void main(String arg[]){
        String S1 = "Tony";
        String S2 = "Tony";
        String S3 = new String("Tony");
        if(S1 == S2){
            System.out.println("String are equal");
        }else{
            System.out.println("String are not equal");
        }
        if(S1 == S3){
            System.out.println("String are equal");
        }else{
            System.out.println("String are not equal");
        }
        // Intering Concept
        if(S1.equals(S3)){
            // Its return boolean type of String
            System.out.println("String are equal");
        }else{
            System.out.println("String are not equal");
        }
    }
}