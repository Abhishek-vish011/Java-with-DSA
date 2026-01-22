public class SelectionSort{
    public static void main(String args[]){
        int arr[] = {3, 4, 5, 1, 2};
        int minIndex = -1;
        int temp;
        for(int i=0;i<arr.length;i++){
            minIndex = i;
            for(int j=i;j<arr.length;j++){
               if(arr[minIndex]>arr[j]){
                minIndex = j;
               }
            }
            temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
    }
}