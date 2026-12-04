/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    int diameter =0;

    public int diameterOfBinaryTree(TreeNode root) {

        int diam = calculateDiam(root);       

        return diameter; 
    }


    public int calculateDiam (TreeNode root){

        if(root == null)return 0;


        int diam1 = calculateDiam(root.left);

        int diam2 = calculateDiam(root.right);


        diameter = Math.max(diameter , diam1+diam2);


        return 1 + Math.max(diam1, diam2);
    }
}
