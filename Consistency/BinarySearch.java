import java.util.*;

public class BinarySearch {

    public static int SearchOperation(int arr[], int key){
        int start = 0;
        int end = arr.length - 1;

        while (start != end) {
            int mid = (start+end)/2;
            if(arr[mid] == key){
                return mid;
            }else if(arr[mid]<key){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n  = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int key = sc.nextInt();
        sc.close();;
        System.out.println(SearchOperation(arr, key));
    }
}
