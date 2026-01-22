public class RemoveDuplicate {
    public static void removeDuplicateChar(String str, int idx, StringBuilder newStr, boolean map[]){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }

        // Kaam
        char currChar = str.charAt(idx);
        if(map[currChar - 'a'] == true){
           removeDuplicateChar(str, idx+1, newStr, map);
        }else{
            map[currChar - 'a'] = true;
            removeDuplicateChar(str, idx+1, newStr.append(currChar), map);
        }
    }
    public static void main(String[] args) {
        String str = "appnnacollege";
        StringBuilder newStr = new StringBuilder("");
        boolean map[] = new boolean[26];
        removeDuplicateChar(str, 0, newStr, map);
    }
    
}
