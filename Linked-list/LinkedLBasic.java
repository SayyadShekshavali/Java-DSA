class Node{
    
    int data;
    Node next;

    public Node(int data) {
      this.data=data;
      this.next=null;
    }
    
}
public class LinkedLBasic {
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
    }
     public void display(){
        Node temp=head;
        int size=0;
        while(temp!=null){
            System.out.print(temp.data+"-->");
            size++;
        temp=temp.next;
        }
        System.out.println(size);
     }
     public void addFirst(int data){
        Node newnNode=new Node(data);
        Node temp=head;
        newnNode.next=temp;
        head=newnNode;
     }
    public void deleteNode(int key){
       Node temp = head, prev = null;
    // handling of second node deletion
    if (temp != null && temp.data == key) {
        head = temp.next; 
        return ;
    }

    while (temp != null && temp.data != key) {
        prev = temp;
        temp = temp.next;
    }
    if (temp == null) {
        return ;
    }
    prev.next = temp.next;
    return ;
    }
    public boolean find(int key){
        Node temp=head;
        while(temp!=null){
            if(temp.data==key)return true;
            temp=temp.next;
        }
        return  false;
    }
 public static void main(String[] args) {
     LinkedLBasic list=new LinkedLBasic();
   list.add(10);
   list.add(20);
   list.add(30);
   list.add(40);
   list.addFirst(01);
   list.deleteNode(30);
   System.out.println(list.find(80));
   list.display();


 }    
} 
