import java.util.*;
public class insertionSort{
    public static void insertion(int arr[]){
        for(int i=0;i<arr.length;i++){
            int curr = arr[i];
            int prew = i-1;
          // finding out the coreect position to insert
            while(prew>=0 && arr[prew]>curr){
                arr[prew+1] = arr[prew];
                prew--;
            }
            //insertion
            arr[prew+1] = curr;
        }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String arg[]){
        int arr[] = {5,4,1,3,2};
        insertion(arr);
        printArr(arr);
    }
}