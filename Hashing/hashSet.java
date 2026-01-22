import java.util.HashSet;
import java.util.Iterator;

public class hashSet {
    public static void main(String args[]){
        HashSet<String> cities = new HashSet<>();
            // Unorder
        cities.add("Bhopal");
        cities.add("Sehore");
        cities.add("Dewas");
        cities.add("Indore");

        // Iterator it = cities.iterator();
        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }

        for(String city : cities){
            System.out.println(city);
        }

        // set.add(2);
        // set.add(4);
        // set.add(5);
        // set.add(7);
        // set.add(2);

        // System.out.println(set);

        // if(set.contains(2)){
        //     System.out.println("Contain value 2");
        // }

        // set.remove(4);
        // System.out.println(set);
        // set.clear();
        // System.out.println(set);
        // System.out.println(set.isEmpty());
    }
    
}
