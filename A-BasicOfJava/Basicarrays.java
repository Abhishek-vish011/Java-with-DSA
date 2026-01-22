import java.util.Arrays;
public class Basicarrays{
    public static void main(String[] args){
        // Non-primitive data type
        int[] arr = new int[3];
        arr[0]=55;
        arr[1]=35;
        arr[2]=45;
        System.out.println(arr[0]);
       
    //    length
    System.out.println(arr.length);

    // SortArrays
    Arrays.sort(arr);
    System.out.println(arr[0]);

    int[] nums = {20, 25, 12};

    // 2D Arrays
    int[][] marks = {{65, 45, 30},{76, 84, 55}};
    System.out.println(marks[0][0]);

    }
}