class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> count = new HashMap<Integer,Integer>();
        int sum = 0;
        int ans = 0;
        count.put(0,1);
        for(int i=0;i<nums.length;i++)
        {
            sum += nums[i];
            ans += count.getOrDefault(sum-k,0);
            count.put(sum,count.getOrDefault(sum,0)+1);
        }
        return ans;
    }
}