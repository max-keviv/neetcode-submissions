class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length, l = 0;
        for(int i=0;i<n;i++){
            if(nums[i]>0) {
                int tmp = nums[i];
                nums[i] = nums[l];
                nums[l] = tmp;
                l++;
            }
        } 
        for(int i=0;i<l;i++) {
            int idx = Math.abs(nums[i])-1;
            if(idx < l)
            nums[idx] = Math.abs(nums[idx])*-1;
        }
        //  System.out.println();
        // for(int i=0;i<nums.length;i++) System.out.print(nums[i] + " ");
        // System.out.println();
        for(int i=0;i<l;i++)
        {
            if(nums[i] >= 0) return i+1;
        }
        return l+1;
    }
}