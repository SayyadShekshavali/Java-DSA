class Node {
    int data;
    Node prev;
    Node next;

    public Node(int data) {
    this.data=data;
    this.prev=null;
    this.next=null;
    }
    
}
public class DLL {
    Node head;
    public void Addfirst(int data){
        Node newNode=new Node(data);
       newNode.next=head;
        if(head!=null){
           head.prev=newNode;
       }
       head=newNode;
    }
    public void DeleteNode(int key){
        // Case 1: Empty list
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    
    Node temp = head;
    
    // Case 2: Delete head node
    if (temp.data == key) {
        head = temp.next;
        
        if (head != null) {  // If list has more nodes
            head.prev = null;
        }
        
        System.out.println("Deleted " + key);
        return;
    }
    
    // Case 3: Search for the node in rest of list
    while (temp != null && temp.data != key) {
        temp = temp.next;
    }
    
    // Case 4: Key not found
    if (temp == null) {
        System.out.println("Key " + key + " not found");
        return;
    }
    
    // Case 5: Delete middle or last node
    // Update previous node's next pointer
    if (temp.prev != null) {
        temp.prev.next = temp.next;
    }
    
    // Update next node's prev pointer
    if (temp.next != null) {
        temp.next.prev = temp.prev;
    }
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        DLL dlist=new DLL();
        dlist.Addfirst(10);
         dlist.Addfirst(20);
          dlist.Addfirst(30);
           dlist.Addfirst(40);
           dlist.DeleteNode(40);
           dlist.display();
    }
}
