class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            long largest=Long.MIN_VALUE,smallest=Long.MAX_VALUE;
            for(int j=i;j<n;j++){
                largest=Math.max(largest,nums[j]);
                smallest=Math.min(smallest,nums[j]);
                sum+=largest-smallest;
            }
        }
        return sum;

    }
}