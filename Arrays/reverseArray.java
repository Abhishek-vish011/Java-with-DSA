public class reverseArray{
    public static void reverseFun(int arr[]){
        int first = 0;
        int last = arr.length-1;
        while(first<last){
              int tem = arr[last];
               arr[last]=arr[first];
               arr[first]=tem;
               first++;
               last--;
        }
    
    }
    public static void main(String arg[]){
        int arr[] = {2,4,6,8,10};
        reverseFun(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}