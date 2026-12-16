class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        Map<Integer,Integer> count = new HashMap<>();
        for(int i=0;i<n;i++) count.put(nums[i],count.getOrDefault(nums[i],0)+1);
        for(int i=0;i<n;i++)
        {
            count.put(nums[i],count.getOrDefault(nums[i],0)-1);
            if(i>0&&nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<n;j++){
                count.put(nums[j],count.getOrDefault(nums[j],0)-1);
                if(j>i+1&&nums[j]==nums[j-1]) continue;
                for(int k=j+1;k<n;k++)
                {
                    count.put(nums[k],count.getOrDefault(nums[k],0)-1);
                    if(k>j+1&&nums[k]==nums[k-1]) continue;

                    long fourth = (long) target - nums[i] - nums[j] - nums[k];
                    if(fourth > Integer.MAX_VALUE || fourth < Integer.MIN_VALUE) continue;
                    if(count.containsKey((int)fourth) && count.get((int)fourth) > 0){
                        ans.add(new ArrayList<Integer>(Arrays.asList(nums[i],nums[j],nums[k],(int)fourth)));
                    }
                }
                for(int k=j+1;k<n;k++){
                    count.put(nums[k],count.getOrDefault(nums[k],0)+1);
                }
            }
            for(int j=i+1;j<n;j++){
                    count.put(nums[j],count.getOrDefault(nums[j],0)+1);
                }
        }
        return ans;
    }
}