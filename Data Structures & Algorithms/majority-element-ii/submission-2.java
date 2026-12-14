class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int k = 3;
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
        List<Integer> ans = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry: count.entrySet()){
            int c = 0;
            for(int i=0;i<nums.length;i++)
            {
                if(nums[i] == entry.getKey()){
                    System.out.println(nums[i]);
                     c++;
                     }
            }
            System.out.println(c + " " + entry.getKey() + " " + entry.getValue());
            if(c > nums.length/3) ans.add(entry.getKey());
        }
        return ans;
    }
}