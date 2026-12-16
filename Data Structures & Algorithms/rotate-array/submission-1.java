class Solution {
    public void reverse(int i, int j, int[] nums)
    {
        while(i<j)
        {
            int tmp = nums[i];
            nums[i] = nums[j];
            nums[j] = tmp;
            i++;
            j--;
        }
    }
    public void rotate(int[] nums, int k) {

        int n = nums.length;
        k=k%n;
        reverse(0,n-1,nums);
        reverse(0,k-1,nums);
        reverse(k,n-1,nums);
    }
}

// k = 1 
// 1,2,3,4,5,6,7,8
// 8,1,2,3,4,5,6,7

// k = 2
// 1,2,3,4,5,6,7,8
// 7,8,1,2,3,4,5,6

// k = 3
// 1,2,3,4,5,6,7,8
// 6,7,8,1,2,3,4,5
