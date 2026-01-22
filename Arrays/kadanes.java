public class kadanes{
    public static void kadanesAlgo(int numbers[]){
        int curSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
           curSum = curSum + numbers[i];
           if(curSum < 0){
            curSum = 0;
           }
           maxSum = Math.max(curSum, maxSum);
        }
        
        System.out.print("Max sum of Subarrays: "+maxSum);
    }

        public static void main(String arg[]){
            int numbers[] = {2, -1, 0, 1, 3};
            kadanesAlgo(numbers);
        }
}