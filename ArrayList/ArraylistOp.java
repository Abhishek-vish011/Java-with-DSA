import java.util.ArrayList;

public class ArraylistOp {

    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();

        // add element   O(1)
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(1, 9);

        System.out.println(list);
        
        // Get element   O(1)
        int ele = list.get(3);
        System.out.println(ele);

        // Remove element  O(n)
        list.remove(3);
        System.out.println(list);

        // Set
        list.set(2, 10);
        System.out.println(list);

        // contains
        System.out.println(list.contains(2));
        System.out.println(list.contains(10));
        System.out.println(list.contains(13));
        
    }
}