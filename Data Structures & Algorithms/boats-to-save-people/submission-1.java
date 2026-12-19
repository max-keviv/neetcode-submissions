class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int ans = 0;
        int l=0,n=people.length,r=n-1;
        while(l<=r){
            if(people[l] + people[r] > limit ){
                r--;
                ans++;
            }
            else{
                ans += (r-l+2)/2;
                break;
            }
        }
        return ans;
    }
}