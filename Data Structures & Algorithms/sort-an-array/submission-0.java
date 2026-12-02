class Solution {
    public void mergeSort(int l, int r, int[] nums)
    {
        if(l >= r) return;
        int mid = (l+r)/2;
        mergeSort(l,mid,nums);
        mergeSort(mid+1,r,nums);
        int p = l, q = mid+1, t = l;
        while(t <= mid){
            if(nums[t] > nums[q]){
                int tmp = nums[t];
                nums[t] = nums[q];
                nums[q] = tmp;
                int k = q;
                while(k<r && nums[k] > nums[k+1]){
                    int temp = nums[k];
                    nums[k] = nums[k+1];
                    nums[k+1] = temp;
                    k++;
                }
                t++;
            }
            else{
                t++;
            }
        }
        // for(int i=l;i<=r;i++)
        // System.out.print(nums[i] + " ");
        // System.out.println();
    }
    public int[] sortArray(int[] nums) {
        int l = 0, r = nums.length;
        mergeSort(0,r-1,nums);
        return nums;
    }
}