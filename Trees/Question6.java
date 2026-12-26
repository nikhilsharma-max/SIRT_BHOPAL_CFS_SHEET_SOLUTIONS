/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    public boolean search(Node root, int target) {
        // code here
        if(root==null)return false;
        if(root.data==target){
            return true;
        }
        if(root.data<target){
            return search(root.right,target);
        }else{
            return search(root.left,target);
        }
    }
}