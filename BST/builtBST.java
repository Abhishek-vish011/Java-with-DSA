import java.util.ArrayList;

public class builtBST{

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
        }
        
    }

    public static Node insertion(Node root, int val){
        if(root == null){
            root = new Node(val);
            return root;
        }

        if(root.data > val){
            root.left = insertion(root.left, val);
        }else{
            root.right = insertion(root.right, val);
        }
        return root;
    }

    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    /*****************Searching**************************/

    public static boolean searchBST(Node root, int key){
        if(root == null){
            return false;
        }

        if(root.data == key){
            return true;
        }

        if(root.data>key){
           return searchBST(root.left, key);
        }else{
           return searchBST(root.right, key);
        }
    }

    /******************Delete Node in BST *****************************/

     public static Node findInorderSuccessor(Node root){
        while(root.left!=null){
            root = root.left;
        }
        return root;
    }
    public static Node deleteNode(Node root, int val){
        if(root.data < val){
            root.right = deleteNode(root.right, val);
        }else if(root.data > val){
            root.left = deleteNode(root.left, val);
        }else{
            //  Case:- 1
            if(root.left == null && root.right == null){
                return null;
            }

            // Case:- 2
            if(root.right == null){
                return root.left;
            }else if(root.left == null){
                return root.right;
            }

            // Case:- 3

            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;
            root.right = deleteNode(root.right, IS.data);
        }
        return root;
       
    }


    /**********************Print in Range************************/

    public static void printInRange(Node root, int k1, int k2){
        if(root == null){
            return;
        }
        if(root.data>=k1 && root.data<=k2){
            printInRange(root.left, k1, k2);
            System.out.println(root.data+" ");
            printInRange(root.right, k1, k2);
        }else if(root.data < k1){
            printInRange(root.left, k1, k2);
        }else{
            printInRange(root.right, k1, k2);
        }
    }

    public static void printPath(ArrayList<Integer>path){
        for(int i=0;i<path.size();i++){
            System.out.print(path.get(i)+" ->");
        }
        System.out.println("Null");
    }

   public static void printPathRoot2leaf(Node root, ArrayList<Integer>path){
    if(root == null){
        return;
    }
    path.add(root.data);
    if(root.left == null && root.right == null){
        printPath(path);
    }

    printPathRoot2leaf(root.left, path);
    printPathRoot2leaf(root.right, path);
    path.remove(path.size()-1);
   }


   public static boolean isValidBST(Node root, Node min, Node max){
    if(root==null){
        return true;
    }

    if(min!=null && root.data <= min.data){
        return false;
    }else  if(max!=null && root.data >= max.data){
        return false;
    }

    return isValidBST(root.left, min, root) && isValidBST(root.right, root, max);
    
   }
    public static void main(String[] arg){
        int values[] = {8, 5, 3, 1, 4, 7, 6, 10, 11, 14};
        Node root = null;

        for(int i=0;i<values.length;i++){
           root = insertion(root, values[i]);
        }

        inorder(root);
        System.out.println();


        // System.out.print(searchBST(root, 4));


        // root = deleteNode(root, 10);
        // System.out.println();
        // inorder(root);

        // printInRange(root, 5, 11);

        // printPathRoot2leaf(root, new ArrayList<>());

        if(isValidBST(root, null, null)){
            System.out.println("Valid");
        }else{
            System.out.println("Not Valid");
        }
    }
}