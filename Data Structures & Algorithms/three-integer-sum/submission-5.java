class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        Map<Integer,Integer> count = new HashMap<Integer,Integer>();
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<n;i++) count.put(nums[i],count.getOrDefault(nums[i],0)+1);
        // List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            count.put(nums[i],count.get(nums[i])-1);
            if( i > 0 && nums[i] == nums[i-1]) continue;
            for(int j=i+1;j<n;j++)
            {
                count.put(nums[j],count.get(nums[j])-1);
                if(j>i+1&&nums[j-1] == nums[j]) continue;
                int target = nums[i] + nums[j];
                if(count.get(-target) != null && count.get(-target) > 0){
                    ans.add(new ArrayList<Integer>(Arrays.asList(nums[i],nums[j],-target)));
                }
            }
            for(int j=i+1;j<n;j++) count.put(nums[j],count.get(nums[j])+1);
        }
        return ans;
    }
}
