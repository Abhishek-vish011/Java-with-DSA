import java.util.*;
public class passArguArray{
    public static void update(int marks[], int nonChange){
        nonChange = 10;
        for(int i=0;i<=marks.length-1;i++){
            marks[i] = marks[i]+1;
        }
    }
    public static void main(String arg[]){
        int marks[] = {34, 55, 43};
        int nonChange = 5;
        update(marks, nonChange);
        System.out.println(nonChange);
         for(int i=0;i<=marks.length-1;i++){
            System.out.print(marks[i]+ " ");
        }
        System.out.println();
    }
}