class Solution {
    public int majorityElement(int[] nums) {
        int k = 2;
        HashMap<Integer,Integer> count = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            count.put(nums[i],count.getOrDefault(nums[i],0)+1);
            if(count.size()>=k){
                Iterator<Map.Entry<Integer,Integer>> it = count.entrySet().iterator();
                while(it.hasNext())
                {
                    Map.Entry<Integer,Integer> entry = it.next();
                    entry.setValue(entry.getValue()-1);
                    if(entry.getValue() == 0) it.remove();
                }
            }
        }
        for(Map.Entry<Integer,Integer> entry: count.entrySet()) return entry.getKey();
        return 0;
    }
}