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
    Map<Integer, Integer> map = new HashMap<>();
    int preIdx = 0;
    private TreeNode solve(int pre[], int left, int right){
        if(left > right) return null;

        int rootVal = pre[preIdx++];
        TreeNode root = new TreeNode(rootVal);

        int mid = map.get(rootVal);
        root.left =  solve(pre, left, mid-1);
        root.right = solve(pre, mid+1, right);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length; 
        for(int i= 0;i<n;i++){
            map.put(inorder[i], i);
        }
        return solve(preorder,0,preorder.length-1);
    }
}