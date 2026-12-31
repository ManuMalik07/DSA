class Solution {
    public int findCenter(int[][] edges) {
    int n = edges[0][0];
    int m = edges[0][1];
    int nn=edges[1][0];
    int mm = edges[1][1];
    if(n==nn  || n==mm){
        return n;
    }else return m;


        
    }
}