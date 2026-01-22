import java.util.Stack;

public class NextGreater {
    public static void nextGreatest(int arr[], int nextGreat[]){
        Stack<Integer> s = new Stack<>();

        for(int i=arr.length-1; i>=0; i--){ // left
            while (!s.isEmpty() && arr[s.peek()]<=arr[i] ) { // smaller
                s.pop();
            }
            if(s.isEmpty()){
                nextGreat[i] = -1;
            }else{
                nextGreat[i] = arr[s.peek()];
            }
            s.push(i);
        }
    }
    public static void main(String[] args) {
        int arr[] = {3, 5, 7, 0, 2, 8};
        int nextGreat[] = new int[arr.length];
        
        nextGreatest(arr, nextGreat);
        for(int i=0;i<nextGreat.length;i++){
            System.out.println(nextGreat[i]+"");
        }
    }
    // next Greater Right
    // next Greater Left
    // next Smaller Right
    // next Smaller Left
}
