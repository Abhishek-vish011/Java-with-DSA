import java.util.*;
public class secondRow{
    public static int sumOfRow2(int nums[][]){
        int sum = 0;
            for(int j=0;j<nums[0].length;j++){
                    sum+=nums[1][j];
        }
        return sum;
    }
    public static void main(String arg[]){
        int nums[][] = {{1, 4, 8},
                        {11, 4, 3},
                        {2, 2, 3}};
     System.out.println(sumOfRow2(nums));
    }
}