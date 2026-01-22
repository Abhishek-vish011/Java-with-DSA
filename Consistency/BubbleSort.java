public class BubbleSort{
    public static void main(String args[]){
        int arr[] =  {3, 2, 4, 6, 1, 7, 5};

        for(int i=0;i<arr.length;i++){
            int curr = arr[i];
            int prev = i-1;

            while(prev>=0 && arr[prev]>curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1] = curr;
        }

       for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]+ " ");
       }
    }
}