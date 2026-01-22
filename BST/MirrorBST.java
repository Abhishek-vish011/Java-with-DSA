public class MirrorBST {
    static class  Node {
        int data;
        Node left;
        Node right;
        
        public Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node mirrorBST(Node root){
        if(root == null){
            return null;
        }

        Node leftSub = mirrorBST(root.left);
        Node rightSub = mirrorBST(root.right);
        
        root.left = rightSub;
        root.right = leftSub;

        return root;
    }

    public static void preorder(Node root){
        if(root == null){
            return;
        }
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static Node creatBST(int arr[], int start, int end){
        if(start>end){
            return null;
        }

        int mid = (start+end)/2;
        Node root = new Node(arr[mid]);
         root.left = creatBST(arr, start, mid-1);
         root.right = creatBST(arr, mid+1, end);

         return root;

    }
    public static void main(String[] args){

        // Node root = new Node(8);
        // root.left = new Node(5);
        // root.right = new Node(10);
        // root.left.left = new Node(3);
        // root.left.right = new Node(6);
        // root.right.right = new Node(11);
        
        // preorder(root);
        // root =  mirrorBST(root);
        // preorder(root);


        int arr[] = {3, 5, 6, 8, 10, 11, 12};

        Node root =  creatBST(arr, 0, arr.length-1);
        preorder(root);
    }
    
}
