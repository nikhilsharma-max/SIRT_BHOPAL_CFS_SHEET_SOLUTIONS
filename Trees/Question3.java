/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int val){
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public ArrayList<Integer> postOrder(Node root) {
        // code here
        ArrayList<Integer> al = new ArrayList<>();
        getPostOrder(root,al);
        return al;
    }
    
    public void getPostOrder(Node root, ArrayList<Integer> al){
        if(root==null)return;
        getPostOrder(root.left,al);
        getPostOrder(root.right,al);
        int val = root.data;
        al.add(val);
    }
}