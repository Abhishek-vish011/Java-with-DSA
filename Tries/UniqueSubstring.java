public class UniqueSubstring{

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

public static int countNodes(Node root){
    if(root == null){
        return 0;
    }
    int count = 0;
    for(int i=0; i<26; i++){
        if(root.children[i] != null){
            count += countNodes(root.children[i]);
        }
    }
    return count+1 ;
}
    public static void main(String args[]){
        String str = "ababa";
         
        //suffix -> insert in tries

        for(int i=0;i<str.length();i++){
            String suffix = str.substring(i);
            insert(suffix);
        }

        System.out.println(countNodes(root));
        
    }
}