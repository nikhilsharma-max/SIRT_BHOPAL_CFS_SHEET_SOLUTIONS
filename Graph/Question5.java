class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        // code here #OOPS
        Queue<Integer> q = new LinkedList<>();
        int V = adj.size();
        boolean vis[] = new boolean[V];
        ArrayList<Integer> al = new ArrayList<>();
        q.add(0);
        vis[0] = true;
        while(!q.isEmpty()){
            int curr = q.remove();
            al.add(curr);
            //all neigh of curr
            ArrayList<Integer> neigh = adj.get(curr);
            for(int i = 0;i<neigh.size();i++){
                int ne = neigh.get(i);
                if(!vis[ne]){
                    q.add(ne);
                    vis[ne] = true;
                }
            }
        }
        return al;
    }
}