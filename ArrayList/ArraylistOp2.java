import java.util.ArrayList;

public class ArraylistOp2 {
    public static void main(String args[]){
         ArrayList<Integer> list = new ArrayList<>();

         list.add(3);
         list.add(2);
         list.add(5);
         list.add(1);
         list.add(4);

         System.out.println(list.size());

         for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
         }
         System.out.println();

         int maxinum = Integer.MIN_VALUE;
         for(int i=0;i<list.size();i++){
            // if(list.get(i)>maxinum){
            //     maxinum = list.get(i);
            // }
            maxinum = Math.max(maxinum, list.get(i));
         }
         System.out.println(maxinum);

        // //  Reverse Arrays
        //  for(int i=list.size()-1; i>=0; i--){
        //     System.out.print(list.get(i)+" ");
        //  }
        //  System.out.println();

        //  System.out.println(list.reversed());
    }
    
}
