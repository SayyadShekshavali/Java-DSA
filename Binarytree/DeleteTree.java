public class DeleteTree {
    public static  class TreeNode{
        int val;
        TreeNode right;
        TreeNode left;
    
     TreeNode(int val,TreeNode left,TreeNode right){
       this.val=val;
        this.right=right;
        this.left=right;
    }
}
public static void main(String[] args){
        TreeNode rightChild=new TreeNode(3, null, null);
        TreeNode leftChild=new TreeNode(5, null, null);
        TreeNode root=new TreeNode(1, leftChild, rightChild);
    }
}
