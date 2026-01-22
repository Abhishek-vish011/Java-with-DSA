public class InsertionSort {
    public static void main(String args[]){
        int arr[] = {5, 4, 3, 2, 1};
        
        for(int i=0;i<arr.length;i++){
            int cur = arr[i];
            int prev = i-1;
            while (prev>=0 && arr[prev]>cur) {
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = cur;
        }

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+ " ");
        }
    }
    
}
