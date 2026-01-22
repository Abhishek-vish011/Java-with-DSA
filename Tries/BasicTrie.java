public class BasicTrie{

    static class Node {
      Node children[] = new Node[26];
      boolean eow = false;

     public Node(){
        for(int i=0; i<26; i++){
            children[i] = null;
        }
      }
    }

    public static Node root = new Node();

    public static void insert(String word){
        Node cur = root;
        for(int level=0;level<word.length();level++){
            int idx = word.charAt(level) - 'a';
            if(cur.children[idx]== null){
               cur.children[idx] = new Node();
            }
            cur = cur.children[idx];
        }

        cur.eow = true;
    }

    public static boolean searching(String key){
        Node cur = root;
        for(int level=0;level<key.length();level++){
           int idx = key.charAt(level) - 'a';
           if(cur.children[idx] == null){
            return false;
           }
           cur = cur.children[idx];
        }

        return cur.eow == true;
    }


    public static boolean wordBreak(String key){

        if(key.length() == 0){
            return true;
        }
        for(int i=1;i<=key.length();i++){
           if(searching(key.substring(0, i))  &&   wordBreak(key.substring(i))){
            return true;
           }
         
        }

        return false;
    }

    // StartWtih Problem 

    public static boolean starWtih(String prefix){
        Node cur = root;

        for(int i=0;i<prefix.length();i++){
            int idx = prefix.charAt(i) - 'a';
            if(cur.children[idx] == null){
                return false;
            }
            cur = cur.children[idx];
        }
        return true;
    }
    public static void main(String args[]){
        String arr[] = {"apple", "app", "mango", "man", "woman"};

        String prefix1 = "app";
        String prefix2 = "moon";

        for(int i=0;i<arr.length;i++){
            insert(arr[i]);
        }
         System.out.println(starWtih(prefix1));
         System.out.println(starWtih(prefix2));
        // System.out.println(searching( "thee"));
        // System.out.println(searching( "thor"));

        // String key = "ilikesamsung";
        // System.out.println(wordBreak(key));
    }
}