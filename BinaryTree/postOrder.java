public class postOrder {
    public static void main(String[] args) {
        TreeNode root=new TreeNode(1);
        root.left=new TreeNode(2);
        root.right=new TreeNode(3);
        root.left.left=new TreeNode(4);
        root.left.right=new TreeNode(5);
        postorder(root);
    }
    public static void postorder(TreeNode root){
        if(root==null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");    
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
