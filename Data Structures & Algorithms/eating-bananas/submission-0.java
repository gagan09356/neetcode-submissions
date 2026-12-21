class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1, high = Integer.MIN_VALUE;
        for(int i = 0; i < piles.length; i++){
            high = Math.max(high, piles[i]);
        }
        int ans = Integer.MAX_VALUE;
        while(low <= high){
            int mid = (low + high)/2;
            boolean isPossibleToEat = canEatInHours(mid, piles, h);
            if(isPossibleToEat){
                ans = Math.min(ans, mid);
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return ans;
    }

    boolean canEatInHours(int mid, int[] piles, int h){
        int eat = 0;
        for(int i = 0; i < piles.length; i++){
            eat += Math.ceil((double)piles[i]/(double)mid);
            if(eat > h) return false;
        }
        return true;
    }
}
