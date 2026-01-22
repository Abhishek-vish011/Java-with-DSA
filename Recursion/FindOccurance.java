public class FindOccurance {
    public static void PrinctOccurance(int arr[], int key){
        int n = arr.length;
        if(n<0){
            System.out.println(n);
        }
        if(key != arr[n]){
            PrinctOccurance(arr[n-1], key);
        }
    }
    public static void main(String[] args) {
        int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        int key = 2;
        PrinctOccurance(arr, key);
    }
    
}
