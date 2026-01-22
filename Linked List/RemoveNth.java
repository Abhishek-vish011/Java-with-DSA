public class RemoveNth {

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

    public void removeNthFromEnd(int n){
       int size = 0;
       Node temp = head;
       while (temp != null) {
           temp = temp.next;
           size++;
       }
       if(n == size){
        head = head.next; //removeFirst
        return;
       }

       int i= 1;
       int iToFind = size - n;
       Node prev = head;
       while (i < iToFind) {
        prev = prev.next;
        i++;
       }
       prev.next = prev.next.next;
       return;
    }
   
       public static void main(String[] args) {
        RemoveNth ll = new RemoveNth();
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(4);
        ll.addLast(5);
        ll.print();
        
        ll.removeNthFromEnd(2);
        ll.print();

    }
}
