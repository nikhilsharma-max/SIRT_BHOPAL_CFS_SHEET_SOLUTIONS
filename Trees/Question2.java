/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;
    Node(int item){
        data = item;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> inOrder(Node root) {
        // code here
        ArrayList<Integer> al = new ArrayList<>();
        getInOrder(root,al);
        return al;
    }
    public void getInOrder(Node root, ArrayList<Integer> al){
        if(root==null)return;
        getInOrder(root.left,al);
        int val = root.data;
        al.add(val);
        getInOrder(root.right,al);
    }
}