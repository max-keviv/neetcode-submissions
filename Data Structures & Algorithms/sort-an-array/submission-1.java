class Solution {
    public void mergeSort(int l, int r, int[] nums)
    {
        if(l >= r) return;
        int mid = (l+r)/2;
        mergeSort(l,mid,nums);
        mergeSort(mid+1,r,nums);
        int sorted[] = new int[r-l+1];
        int k = l, j = mid+1, i = 0;
        while(k <= mid && j <= r){
            sorted[i++] = nums[k] < nums[j] ? nums[k++] : nums[j++];
        }
        while(k <= mid){
            sorted[i++] = nums[k++];
        }
        while(j <= r){
            sorted[i++] = nums[j++];
        }
        
        for(int p=0;p<r-l+1;p++)
        nums[l+p] = sorted[p];
    }
    public int[] sortArray(int[] nums) {
        int l = 0, r = nums.length;
        mergeSort(0,r-1,nums);
        return nums;
    }
}