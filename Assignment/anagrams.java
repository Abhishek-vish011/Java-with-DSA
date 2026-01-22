import java.util.*;
public class anagrams{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();
        String str2 = sc.next();
        str1 = str1.toLowerCase();
        str2 = str1.toLowerCase();
        if(str1.length() == str2.length()){
            char[] str1Array = str1.toCharArray();
            char[] str2Array = str2.toCharArray();

            Arrays.sort(str1Array);
            Arrays.sort(str2Array);
            
            boolean result = Arrays.equals(str1Array, str2Array);
            if(result){
                System.out.println(str1+ " " + str2 + " are anagrams of each other");
            }else{
                 System.out.println(str1+ " " + str2 + " are not anagrams");
            }
        }else{
             System.out.println(str1+ " " + str2 + " are not anagrams of each other");
        }
    }
}