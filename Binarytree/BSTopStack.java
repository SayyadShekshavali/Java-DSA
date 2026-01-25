
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
public class BSTopStack {
    static class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
    }
    public static  Node buildBST(Node root,int val){
      if(root==null){
       return  new Node(val);
      }
      if(val<root.data){
        root.left=buildBST(root.left, val);
      }else{
        root.right=buildBST(root.right, val);
      }
      return root;
    }
    public static void inOrder(Node root){
      if(root==null){
      return ;
      }
         inOrder(root.left);
         System.out.println(root.data);
         inOrder(root.right);
    }
    public static void stackPreorder(Node root){
      if(root==null)return;
      
      Stack<Node> stack=new Stack<>();
      stack.push(root);
      while(!stack.isEmpty()){
        Node curr=stack.pop();
        System.out.println(curr.data);
        if(curr.right!=null){
          stack.push(curr.right);
        }
        if(curr.left!=null){
          stack.push(curr.left);
        }
      }
    }

    public static void stackInorder(Node root){
       Stack<Node> stack=new Stack<>();
      Node curr=root;
       while(curr!=null||!stack.isEmpty()){
        while(curr!=null){
          stack.push(curr);
           curr=curr.left;
        }
        curr=stack.pop();
        System.out.println(curr.data);
        curr=curr.right;
       }
    }
    public static void stackPostorder(Node root){
      if(root==null)return;
        Stack<Node> stack1=new Stack<>();
          Stack<Node> stack2=new Stack<>();
          stack1.push(root);
          while(!stack1.isEmpty()){
                 Node curr=stack1.pop();
                 stack2.push(curr);
                 if(curr.left!=null){
                  stack1.push(curr.left);
                 } 
                 if(curr.right!=null){
                  stack1.push(curr.right);
                 }
          }
          while(!stack2.isEmpty()){
            System.out.println(stack2.pop().data);
          }
      
    }
    public static void levelOrder(Node root){
      if(root==null)return;
      Queue<Node> queue=new LinkedList<>();
      queue.add(root);
      while(!queue.isEmpty()){
        int size=queue.size();
        for(int i=0;i<size;i++){
          Node curr=queue.poll();
          System.out.println(curr.data);
        if(curr.left!=null){
          queue.add(curr.left);
        }
         if(curr.right!=null){
          queue.add(curr.right);
        }
        
      }
    }
  }
  public static int height(Node root){
    if(root==null)return 0;
    int left=height(root.left);
    int right=height(root.right);
    return 1+Math.max(left,right);
  }
  public static int Minval(Node root,int p,int q){
    if(root.data==p||root.data==q||root==null){
      return root.data;
    }
    int left=Minval(root.left,p,q);
    int right=Minval(root.right,p,q);
    return Math.min(left.data,right.data);
  }
    public static void main(String[] args) {
        Node root=null;
        int[] num={5, 3, 7, 1, 4, 6};
        for(int i=0;i<num.length;i++){
         root=buildBST(root,num[i]);
        }
         System.out.println(" Pre-Order");
        stackPreorder(root);
        System.out.println(" In inOrder");
         stackInorder(root);
         System.out.println("Postorder");
         stackPostorder(root);
         System.out.println("Level-by-level");
         levelOrder(root);
         System.out.println("Height:"+height(root));
    }
}
