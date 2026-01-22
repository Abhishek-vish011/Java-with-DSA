import java.util.*;
public class largestNumber{
    public static void largestNum(int arr[]){
        int larger = Integer.MIN_VALUE; // -INFINITY
        int smaller = Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(larger<arr[i]){
                larger = arr[i];
            }
            if(smaller>arr[i]){
                smaller = arr[i];
            }
        }
        System.out.println("Largest Number is: " +larger);
        System.out.println("Smallest Number is: " +smaller);
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Size of arr: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<arr.length;i++){
            System.out.print("Enter a "+ (i+1) +"th value: ");
            arr[i]=sc.nextInt();
        }
        largestNum(arr);
    }
}