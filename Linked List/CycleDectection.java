public class CycleDectection {
    public static class  Node {
        int data;
        Node next;
   
        public Node(int data){
           this.data = data;
           this.next = null;
        }
       }
       public static Node head;
       public static Node tail;
       public static int size;
   
       public void addFirst(int data){
           // Step1 = Create new node
           Node newNode = new Node(data);
           size++;
           if(head == null){
               head = tail = newNode;
               return;
           }
           // Step2 - newNode next = head
           newNode.next = head; //link
   
           // Step3 - head = newNode
           head = newNode;
       }
       public void addLast(int data){
          Node newNode = new Node(data);
          size++;
          if(head == null){
           head = tail = newNode;
           return;
          }
          tail.next = newNode;
          tail = newNode;
       }

       public void print(){
        if(head == null){
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static boolean isCycle(){ 
        Node slow = head;
        Node fast = head;

        while (fast!=null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow == fast){
                return true;
            }
        }
        return false;
    }

       public static void main(String[] args) {
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head;
        System.out.println(isCycle());
    }
}
