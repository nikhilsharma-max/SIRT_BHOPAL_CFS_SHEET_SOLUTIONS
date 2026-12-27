class Solution {
    public int[][] adjToMat(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();//number of vertex
        int matrix[][] = new int[V][V];
        for(int i = 0;i<V;i++){
            ArrayList<Integer> neigh = adj.get(i);
            for(int j = 0;j<neigh.size();j++){
                int ne = neigh.get(j);
                matrix[i][ne] = 1;
            }
        }
        return matrix;
    }
}
