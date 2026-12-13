class Solution {
    ArrayList<Integer> main ;
    ArrayList<Integer> secondary ;
    public Solution(int n, int[] blacklist) {
        main = new ArrayList<>();
        secondary = new ArrayList<>();
        HashSet<Integer> temp = new HashSet<>();
        for( int i :  blacklist)
            temp.add(i);
        for( int i = 0 ; i<n ; i++){
            if( !temp.contains(i))
                main.add(i);
            if( main.size() == 20000) break;
        }
        Collections.shuffle(main);
    }   
    
    public int pick() {
        if( main.size() > 1){
            int a = main.remove(main.size() - 1);
            secondary.add(a);
            return a;
        }
        else{
            int a = main.remove(main.size() - 1);
            secondary.add(a);
            main = secondary;
            secondary = new ArrayList<>();
            Collections.shuffle(main);
            return a;
        }
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(n, blacklist);
 * int param_1 = obj.pick();
 */