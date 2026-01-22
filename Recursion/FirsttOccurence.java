public class FirsttOccurence {
    public static int occurence(int arr[], int key, int i){
        if(i == arr.length-1){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return occurence(arr, key, i+1);
    }
    public static int lastoccurence(int arr[], int key, int i){
        if(i == arr.length){
            return -1;
        }
        int isFound = lastoccurence(arr, key, i+1);
        if(isFound == -1 && arr[i]==key){
            return i;
        }
        return isFound;
    }
    public static void main(String[] args) {
        int arr[] = {8, 3, 6, 9, 5, 10, 2, 5, 3};
        int key = 5;
       System.out.println(occurence(arr, key, 0));
       System.out.println(lastoccurence(arr, key, 0));
    }
    
}
