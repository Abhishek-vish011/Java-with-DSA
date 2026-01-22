import java.util.*;
public class CountVowels{
    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();
        int count = 0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a' || sentence.charAt(i)=='e' || sentence.charAt(i)=='i' || sentence.charAt(i)=='o' || sentence.charAt(i)=='u'){
                count++;
            }
        }
        System.out.print(count);
    }
}