import java.util.*;
public class duplicatNum{
    // public static boolean duplicate(int num[]){
    //     boolean isDuple = false;
    //     for(int i=0;i<num.length;i++){
    //         for(int j=i+1;j<num.length;j++){
    //             if(num[i]==num[j]){
    //                 isDuple = true;
    //             }
    //         }
    //     }
    //     return isDuple;
    // }

    //2nd Approach
    public static boolean duplicate(int num[]){
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<num.length;i++){
            if(set.contains(num[i])){
                return true;
            }else{
                set.add(num[i]);
            }
        }
        return false;
    }
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a length: ");
        int n = sc.nextInt();
        int num[] = new int[n];
        for(int i=0;i<num.length;i++){
            num[i]=sc.nextInt();
        }
        System.out.println(duplicate(num));
    }
}