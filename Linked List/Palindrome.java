public class Palindrome {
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
// Slow-Fast concept
  public Node findMidNode(Node head){
    Node slow = head;
    Node fast = head;
    while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow; //Mid point
  }
   
  public boolean checkPalindrome(){
    if(head == null || head.next==null){
        return true;
    }

    Node midNode = findMidNode(head);

    Node prev = null;
    Node curr = midNode;
    Node next;
    while (curr != null) {
        next = curr.next;
        curr.next = prev;
        prev = curr;
         curr = next;
    }
   Node right = prev; //rigth half head;
   Node left = head;

   while(right != null){
    if(left.data != right.data){
        return false;
    }
    left = left.next;
    right = right.next;
   }
   return true;
  }
       public static void main(String[] args) {
        Palindrome ll = new Palindrome();
       
        ll.addLast(5);
        ll.addLast(4);
        ll.addLast(4);
        ll.addLast(5);
        ll.print();
        System.out.println(ll.checkPalindrome());

    }
}
