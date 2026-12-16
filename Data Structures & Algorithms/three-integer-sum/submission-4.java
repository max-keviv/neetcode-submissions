class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            int l = i+1, r = n-1;
            if(i>0&&nums[i-1]==nums[i]) continue;
            while(l<r)
            {
                int sum = nums[i] + nums[l] + nums[r];
                if(sum > 0){
                    r--;
                }
                else if(sum < 0) {
                    l++;
                }
                else {
                    ans.add(new ArrayList<Integer>(Arrays.asList(nums[i],nums[l],nums[r])));
                    l++;
                    r--;
                    while(l<r && nums[l-1] == nums[l]) l++;
                }
            }
        }
        return ans;
    }
}
