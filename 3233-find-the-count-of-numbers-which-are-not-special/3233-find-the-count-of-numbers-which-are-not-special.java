class Solution {
    public int nonSpecialCount(int l, int r) {
        int limit = (int)Math.sqrt(r) ;
        boolean[] isPrime = new boolean[limit+1];

        Arrays.fill( isPrime , true);
        for( int i = 2 ; i*i <=limit ; i++  ){
            if( isPrime[i]){
                for( int j = i*i ; j <= limit ; j+=i)
                    isPrime[j] = false;
            }
        }
        int ans = 0;
        for( int i = 2 ; i <= limit ; i++){
            if( isPrime[i] && ( i >= Math.sqrt(l) && i<= limit)) ans++;
        }
        return r-l-ans+1;
    }
}