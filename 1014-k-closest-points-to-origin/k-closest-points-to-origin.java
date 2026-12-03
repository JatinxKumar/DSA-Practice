class Solution {
    public int[][] kClosest(int[][] points, int k) {
        Arrays.sort(points,(a,b)->{
            long d1 = (long) a[0]*a[0] + (long) a[1]*a[1];
            long d2= (long) b[0]*b[0] + (long) b[1]*b[1];
            return Long.compare(d1,d2);
        });
        return Arrays.copyOfRange(points,0,k);
    }
}