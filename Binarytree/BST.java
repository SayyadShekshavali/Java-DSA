import java.util.ArrayList;
import java.util.List;

public class BST{
       static class Node{
   int data;
   Node left;
   Node right;

     Node(int data) {
    this.data=data;
    this.left=null;
    this.right=null;    
    }
}
public  static Node buildBST(Node root,int val){
    if(root==null){
        root =new Node(val);
        return root;
    } 
if(root.data>val){
     root.left=buildBST(root.left, val);
}
else{
    root.right=buildBST(root.right, val);
}
return root;
}


public static boolean Search(Node root,int val){
    if(root==null)return false;
    if(root.data>val){
        return Search(root.left, val);
    }
    else if(root.data==val){
        return true;
    }
    else{
        return Search(root.right, val);
    }
}
public static void inorder(Node root){
    if(root==null){
        return;
    }
    inorder(root.left);
    System.err.print(root.data+"");
    inorder(root.right);
}
public static Node delete(Node root,int val){
    if(root.data>val){
            root.left=delete(root.left, val);
    }
    else if(root.data<val){
     root.right=delete(root.right, val);
    }
    else{
        //case 1
        if(root.left==null&&root.right==null){
            return null;
        }
        //case 2
        if(root.left==null){
            return root.right;
        }
        else if(root.right==null){
            return root.left;
        }
        //case 3
       Node IS=inorderSuccessor(root.right);
       root.data=IS.data;
       root.right=delete(root.right,IS.data);
        }
        return root;
}
public  static Node inorderSuccessor(Node root){
    while(root.left!=null){
   root=root.left;
    }
    return root;
}

public static void printRootToLeafPaths(Node root, List<Integer> path) {
    if (root == null) return;

    // Add current node to path
    path.add(root.data);

    // If it's a leaf, print the path
    if (root.left == null && root.right == null) {
        System.out.println(path);
    } else {
        // Recur for left and right subtrees
        printRootToLeafPaths(root.left, new ArrayList<>(path));
        printRootToLeafPaths(root.right, new ArrayList<>(path));
    }
}

public static void printInRange(Node root, int k1, int k2) {
    if (root == null) return;

    // Traverse left subtree if values might be in range
    if (root.data > k1) {
        printInRange(root.left, k1, k2);
    }

    // Print if current dataue is within range
    if (root.data >= k1 && root.data <= k2) {
        System.out.print(root.data + " ");
    }

    // Traverse right subtree if dataues might be in range
    if (root.data < k2) {
        printInRange(root.right, k1, k2);
    }
}

    public static void main(String[] args){
     int[] values={5,1,3,4,2,7};
Node root=null;
for (int i = 0; i < values.length; i++) {
    root=buildBST(root, values[i]);
}
inorder(root);

 System.out.println("");
// if( Search(root, 10)){
//     System.out.println("Found");
// }else{
//     System.out.println("Not found");
// }
printInRange(root, 3, 7);

printRootToLeafPaths(root, new ArrayList<>());

root=delete(root, 1);
inorder(root);

}
}