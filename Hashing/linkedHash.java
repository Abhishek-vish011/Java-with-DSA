import java.util.*;
public class linkedHash {
    public static void main(String args[]){
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();

        lhm.put("IND", 200);
        lhm.put("US", 400);
        lhm.put("AUS", 209);

        System.out.println(lhm);
    }
}
