import java.util.ArrayList;

public class ContainerWater {

    public static void maxWaterContain(ArrayList<Integer> list){
        int maxAmountWater = 0;
        int left = 0;
        int right = list.size()-1;
        while(left<right){
            int maxHt = Math.min(list.get(left), list.get(right));
            int width = right - left;
            int curWater = maxHt * width;
            maxAmountWater = Math.max(curWater, maxAmountWater);
            if(list.get(left)<list.get(right))
            left++;
            else
            right--;
        }
        System.out.println(maxAmountWater);
    }
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(8);
        list.add(6);
        list.add(2);
        list.add(5);
        list.add(4);
        list.add(8);
        list.add(3);
        list.add(7);

        maxWaterContain(list);
       
        // int maxWater = 0;
        // for(int i=0;i<list.size();i++){
        //     for(int j=i+1;j<list.size();j++){
        //         int minHeight = Math.min(list.get(i), list.get(j));
        //         int width = j - i;
        //         int water = minHeight * width;
        //         System.out.println(water+" ");
        //         maxWater = Math.max(maxWater, water);
        //     }
        // }
        // System.out.println("Maximum water store "+maxWater);
    }
    
}
