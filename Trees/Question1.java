/* Structure of Tree Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> preOrder(Node root) {
        //  code here
        ArrayList<Integer> al = new ArrayList<>();
        getPreOrder(root,al);
        return al;
    }
    
    public void getPreOrder(Node root, ArrayList<Integer> al){
        if(root==null)return;
        int val = root.data;
        al.add(val);
        getPreOrder(root.left,al);
        getPreOrder(root.right,al);
    }
}