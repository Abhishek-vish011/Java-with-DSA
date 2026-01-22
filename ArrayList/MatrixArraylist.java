import java.util.*;
public class MatrixArraylist {
    public static void main(String args[]){
      ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
      ArrayList<Integer> list = new ArrayList<>();
      ArrayList<Integer> list2 = new ArrayList<>();
      ArrayList<Integer> list3 = new ArrayList<>();

      for(int i=1;i<=5;i++){
        list.add(i*1);
        list2.add(i*2);
        list3.add(i*3);
      }
      
      mainList.add(list);
      mainList.add(list2);
      mainList.add(list3);

      for(int i=0;i<mainList.size();i++){
        ArrayList<Integer> curList = mainList.get(i);
        for(int j=0;j<curList.size();j++){
            System.out.print(curList.get(j)+" ");
        }
        System.out.println();
      }

      System.out.println(mainList);
    }
    
}
