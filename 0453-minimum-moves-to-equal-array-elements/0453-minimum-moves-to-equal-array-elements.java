class Solution {
    public int minMoves(int[] nums) {
        int n=nums.length;
        int moves=0;
        int min=Integer.MAX_VALUE;
        for(int a:nums)
            min=Math.min(min,a);
        for(int a:nums){
            moves+= a-min;
        }
        return moves;
    }
}