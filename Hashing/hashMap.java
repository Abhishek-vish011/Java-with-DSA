import java.util.*;

public class hashMap{
    public static void main(String args[]){
        // HashMap<String, Integer> map = new HashMap<>();

        // map.put("India", 150);
        // map.put("China", 200);
        // map.put("US", 136);

        // System.out.println(map);

        // int population = map.get("India");
        //   //If not contain return null
        // System.out.println(population);

        // System.out.println(map.containsKey("US"));
        // System.out.println(map.containsKey("Bhopal"));

        // System.out.println(map.remove("China"));
        // System.out.println(map);
        // System.out.println(map.size());
        // System.out.println(map.isEmpty());

        /*******************Itration of HashMap */
         HashMap<String, Integer> map = new HashMap<>();

        map.put("India", 150);
        map.put("China", 200);
        map.put("US", 136);
        map.put("Mumbai", 210);

        Set<String> keys = map.keySet();
        System.out.println(keys);

        for(String k : keys){
            System.out.println("Key="+k+" ,value="+map.get(k));
        }

    }
}