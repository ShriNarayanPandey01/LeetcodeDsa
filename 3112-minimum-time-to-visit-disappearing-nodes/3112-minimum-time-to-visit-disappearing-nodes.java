class Solution {
    public int[] minimumTime(int n, int[][] edges, int[] disappear) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(new Comparator<int[]>(){
            @Override
            public int compare( int[] a, int[] b ){
                return a[1] - b[1];
            }
        });
        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for( int i = 0 ; i< n ; i++) 
            graph.add(new ArrayList<>());
        for( int[] i : edges){
            int a = i[0];
            int b = i[1];
            int w = i[2];
            graph.get(a).add( new int[]{b,w});
            graph.get(b).add( new int[]{a,w});
        }
        int max = -1;

        int[] time = new int[n];
        
        Arrays.fill(time, Integer.MAX_VALUE);
        pq.add(new int[]{0,0});
        time[0] = 0;
 
        while( pq.size() > 0){
            int[] pop = pq.poll();

            if (pop[1] > time[pop[0]]) continue;
            
            for( int[] i : graph.get(pop[0])){
                if( ((i[1]+pop[1]) < time[i[0]]) && ( (pop[1]+i[1] )< disappear[i[0]] )){
                    pq.offer(new int[]{i[0] , i[1]+pop[1]  });
                    time[i[0]] = i[1]+pop[1] ;
                }
                else{
                    continue;
                }
            }
        }
        for( int i = 0 ; i<time.length ; i++)
            if( time[i] == Integer.MAX_VALUE)
                time[i] = -1;
        return time;
    }
}