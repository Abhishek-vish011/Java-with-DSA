import java.util.*;
public class linearSearchArray{
    public static int linearSearch(int number[], int key){
        for(int i=0;i<=number.length-1;i++){
            if(number[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        int number[] = new int[10];
        System.out.print("Enter a key value: ");
        int key = sc.nextInt();
        for(int i=0;i<=number.length-1;i++){
            System.out.print("Enter: ");
            number[i]=sc.nextInt();
        }
        System.out.print("index is: " +linearSearch(number, key));
    }
}