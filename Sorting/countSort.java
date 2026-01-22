import java.util.*;
public class countSort{
    // public static void countedSort(int arr[]){
    //   int largest = Integer.MIN_VALUE;
    //   for(int i=0; i<arr.length;i++){
    //     largest = Math.max(largest, arr[i]);
    //   }
    //   int count[] = new int[largest+1];
    //   for(int i=0;i<arr.length;i++){
    //     count[arr[i]]++;
    //   }
    // //   sorting
    // int j = 0;
    // for(int i=0; i<count.length;i++){
    //     while(count[i]>0){
    //         arr[j] = i;
    //         j++;
    //         count[i]--;
    //     }
    // }
    // }
    
    
    public static void countingSort(int arr[]){
      int maxValue = Integer.MIN_VALUE;
      int n = arr.length;
      for(int i=0;i<n;i++){
        maxValue = Math.max(maxValue, arr[i]);
      }
      
      int count[] = new int[maxValue + 1];
      
      for(int i=0;i<n;i++){
        count[arr[i]]++;
      }
      
      int j = 0;
      for(int i=0;i<count.length;i++){
        if(count[i] != 0){
        while(count[i]!=0){
          arr[j] = i;
          j++;
          count[i]--;
        }
      }
      }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String arg[]){
        int arr[] = {1,4,1,3,2,4,3,7};
        // countedSort(arr);
        countingSort(arr);
        printArr(arr);
    }
}