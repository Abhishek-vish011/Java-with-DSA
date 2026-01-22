import java.util.*;

public class LinkedhashSet {
  public static void main(String[] args) {
     HashSet<String> cities = new HashSet<>();
            // Unorder
        cities.add("Bhopal");
        cities.add("Sehore");
        cities.add("Dewas");
        cities.add("Indore");

        System.out.println(cities);

     LinkedHashSet<String> lhs = new LinkedHashSet<>();
     lhs.add("Bhopal");
     lhs.add("Betul");
     lhs.add("Bangaluru");
     lhs.add("pune");

     System.out.println(lhs);

    TreeSet<String> lts = new TreeSet<>();
     lts.add("Bhopal");
     lts.add("Betul");
     lts.add("Bangaluru");
     lts.add("pune");

     System.out.println(lts);


  }   
}
