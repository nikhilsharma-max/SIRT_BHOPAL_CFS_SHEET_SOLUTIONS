class Solution {

    public int countNodes(Node root) {
        // code here
        int count = getCount(root);
        return count;
        
    }
    public int getCount(Node root){
        if(root==null)return 0;
        int leftAns = getCount(root.left);
        int rightAns = getCount(root.right);
        int count = leftAns+rightAns+1;
        return count;
    }
}