class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max=0;
        int n=piles.length;
        long cnt=-1;
        for(int i=0;i<n;i++)
            max=Math.max(piles[i],max);
        int low=1,high=max;
        while(low<=high){
            int mid=(low+high)/2;
            cnt=check(piles,mid);
            if(cnt<=h){
                high=mid-1;
            }
            else
                low=mid+1;
        }
        return low;
    }
    public static long check(int[] piles,int mid){
        long val=0;
        for(int i=0;i<piles.length;i++){
            val+=(int)Math.ceil((double)piles[i]/mid);
        }
        return val;
    }
}