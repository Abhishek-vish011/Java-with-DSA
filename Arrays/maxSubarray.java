import java.util.*;
public class maxSubarray{
    public static void maxSubarraySum(int numbers[]){
        int curSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            int start = i;
            for(int j=i;j<numbers.length;j++){
                int end = j;
                curSum=0;
                for(int k=start;k<=end;k++){
                    curSum+=numbers[k];
                }
                if(maxSum<curSum){
                    maxSum=curSum;
                }
            }
        }
        
        System.out.print("Max sum of Subarrays: "+maxSum);
    }

        public static void main(String arg[]){
            int numbers[] = {1,-2,6,-1,3};
            maxSubarraySum(numbers);
        }
}