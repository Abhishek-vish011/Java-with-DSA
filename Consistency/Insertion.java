public class Insertion {

    public static void addNewElement(int arr[], int element, int idx){
        int newArr[] = new int[arr.length+1];
        for(int i=0;i<idx;i++){
            newArr[i] = arr[i];
        }
        newArr[idx] = element;
        for(int i=idx;i<arr.length;i++){
            newArr[i+1] = arr[i];
        }

        for(int i=0;i<newArr.length;i++){
            System.out.print(newArr[i]+" ");
        }
    }
    public static void main(String args[]){
        int arr[] = {1, 2, 5, 7, 3, 7};
        int element = 9;
        int idx = 3;
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        addNewElement(arr, element, idx);
    }
    
}
