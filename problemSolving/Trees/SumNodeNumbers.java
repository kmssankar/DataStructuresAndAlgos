package Trees;

public class SumNodeNumbers {

    class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public static void main(String[] args) {

    }

    public int sumNumbersHelper(TreeNode root, int sum) {

        if (root == null) {
            return 0;
        }

        if(root.left == null && root.right == null) {
            return root.val;
        }

        int currentVal = 10* sum + root.val;

        int left =   sumNumbersHelper(root.left , currentVal);
        int right =   sumNumbersHelper(root.right, currentVal);
        return left + right;
    }


}
