import java.util.*;
import java.util.Arrays;
import java.util.Collections;
public class inbuiltSort{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a size: ");
        int n = sc.nextInt();
        Integer arr[] = new Integer[n];
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        // Arrays.sort(arr);
        Arrays.sort(arr, 0, 3,Collections.reverseOrder());
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}