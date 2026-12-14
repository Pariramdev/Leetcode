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
    int postindex;
    HashMap<Integer,Integer>map;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        postindex=postorder.length-1;
        map= new HashMap<>();
        for(int i=0;i<postorder.length;i++){
            map.put(inorder[i],i);
        }
        return construct(inorder,postorder,0,postorder.length-1);

        
    }
    public TreeNode construct(int[]inorder,int[]postorder,int lefti,int righti){
        if(lefti>righti){
            return null;
        }
        int value=postorder[postindex--];
        TreeNode root= new TreeNode(value);
        int index=map.get(value);
        root.right=construct(inorder,postorder,index+1,righti);
        root.left=construct(inorder,postorder,lefti,index-1);
        return root;

    }
}