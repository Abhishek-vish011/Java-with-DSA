import java.util.*;
public class printSubarrays{
    public static void printSubarray(int numbers[]){
        int ts = 0;
        int sum = 0;
        for(int i=0;i<numbers.length;i++){
            int start = i;
            for(int j=i;j<numbers.length;j++){
                int end = j;
                for(int k=start;k<=end;k++){
                    System.out.print(numbers[k]+" ");
                    sum+=numbers[k];
                }
                ts++;
                System.out.print("Total sum of Subarrays: "+sum);
                System.out.println();
                sum=0;
            }
            System.out.println();
        }
        
        System.out.print("Total number of Subarrays: "+ts);
    }

        public static void main(String arg[]){
            int numbers[] = {2,4,6,8,10};
            printSubarray(numbers);
        }
}