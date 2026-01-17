public class inOrder {
    public static void main(String[] args) {
        TreeNode root=new TreeNode(1);
        root.left=new TreeNode(2);
        root.right=new TreeNode(3);
        root.left.left=new TreeNode(4);
        root.left.right=new TreeNode(5);
        inorder(root);
    }
    public static void inorder(TreeNode root){
        if(root==null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data+" ");    
        inorder(root.right);
    }
}
class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
    public TreeNode(int value){
        this.data=value;
    }
    public TreeNode(int val, TreeNode left, TreeNode right) {
          this.data = val;
          this.left = left;
          this.right = right;
    }
}
