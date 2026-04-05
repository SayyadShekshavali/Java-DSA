class Node{
    int data;
    Node prev;
    Node next;

    public Node(int data) {
    this.data=data;
    this.prev=null;
    this.next=null;
    }
}
public class ImporantLL {
    Node head;
    
    public void add(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
        return;
        }
        Node temp=head;
        while(temp.next!=null){
        temp=temp.next;
            }
        temp.next=newNode;
        newNode.prev=temp;
}
public  void display(){
    Node temp=head;
    while(temp!=null){
     System.out.print(temp.data+"-->");
     temp=temp.next;
    }
}
 public void Reverse(){
        Node temp=head;
         Node prev=null;
    while(temp!=null){
         prev=temp.prev;
         temp.prev=temp.next;
         temp.next=prev;
         temp=temp.prev;
      }
       if(prev != null) {
            head = prev.prev;
        }
   }
   public static void main(String[] args) {
     ImporantLL ll=new ImporantLL();
     ll.add(10);
     ll.add(20);
     ll.add(30);
     ll.add(40); 
     ll.display();
     ll.Reverse();
     ll.display();

   } 
}
