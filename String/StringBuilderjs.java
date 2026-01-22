import java.util.*;
public class StringBuilderjs{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("");
        for(char ch='a'; ch<='z'; ch++){
            sb.append(Character.toUpperCase(ch));
        }
        // Time complexity O(26);
        System.out.println(sb);
    }
}