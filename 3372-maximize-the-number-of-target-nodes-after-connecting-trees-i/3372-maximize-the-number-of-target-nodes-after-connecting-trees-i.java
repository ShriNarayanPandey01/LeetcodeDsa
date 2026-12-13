class Solution {
    public int[] maxTargetNodes(int[][] edges1, int[][] edges2, int k) {
        ArrayList<ArrayList<Integer>> tree1 = new ArrayList<>();
        ArrayList<ArrayList<Integer>> tree2 = new ArrayList<>();
        int n = edges1.length + 1 , m = edges2.length+1 ;
        

        for( int i = 0 ; i < Math.max( n , m) ; i++){
            if( i < n){
                tree1.add( new ArrayList<>());
            }
            if(i <m){
                tree2.add( new ArrayList<>());
            }
        }
        for( int[] i : edges1 ){
            tree1.get(i[0]).add(i[1]);
            tree1.get(i[1]).add(i[0]);
        }
        for( int[] i : edges2 ){
            tree2.get(i[0]).add(i[1]);
            tree2.get(i[1]).add(i[0]);
        }

        int max = 0 ;
        for( int i = 0 ; i < m ; i++){
            boolean[] visited = new boolean[m];
            visited[i] = true;
            max = Math.max( max , non(tree2 , visited , k-1 , i));
            visited[i] = false;
        }

        int[] res = new int[n];
        for( int i = 0 ; i < n ; i++){
            boolean[] visited = new boolean[n];
            visited[i] = true;
            res[i] = max + non(tree1 , visited , k , i);
            visited[i] = false;
        }
        return res;
    }
    public int non( ArrayList<ArrayList<Integer>> tree , boolean[] visited , int k , int ind){
        if( k < 0) return 0;
        if (k == 0) return 1;
        int sum = 1;
        for(int i : tree.get(ind)){
            if( !visited[i]){
                visited[i] = true;
                sum +=  non( tree , visited , k-1 , i);
                visited[i] = false;
            }
        }
        return sum;
    }
}