import java.util.*;
public class countSeven{
    public static int countArray(int array[][]){
        int count = 0;
        for(int i=0;i<array.length;i++){
            for(int j=0;j<array[0].length;j++){
                if(array[i][j]==7){
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String arg[]){
        int array[][] = {{4, 7, 8},
                        {8, 8, 7},
                        {1, 7, 7}};
    System.out.println(countArray(array));
    }
}