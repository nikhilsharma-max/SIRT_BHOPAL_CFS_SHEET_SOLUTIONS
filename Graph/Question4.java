class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
        boolean vis[] = new boolean[V];
        ArrayList<Integer> al = new ArrayList<>();
        getDfsRec(adj,al,vis,0);
        return al;
        
    }
    
    public void getDfsRec(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> al,boolean vis[],int src){
        al.add(src);
        vis[src] = true;
        ArrayList<Integer> neigh = adj.get(src);
        for(int i = 0;i<neigh.size();i++){
            int ne = neigh.get(i);
            if(!vis[ne]){
                getDfsRec(adj,al,vis,ne);
            }
        }
    }
}