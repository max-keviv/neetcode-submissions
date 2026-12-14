class Solution {
    void swap(int i, int j, int[] nums)
    {
        // nums[i] = nums[i] + nums[j];
        // nums[j] = nums[i] - nums[j];
        // nums[i] = nums[i] - nums[j];

        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
    public void sortColors(int[] nums) {
        int left = 0, right = nums.length-1, idx = 0;
        while(idx<=right){
            if(nums[idx] == 0)
            {
                swap(left,idx,nums);
                left++;
                idx++;
            }
            else if(nums[idx] == 1){
                idx++;
            }
            else{
                swap(idx,right,nums);
                right--;
            }
        }
    }
}