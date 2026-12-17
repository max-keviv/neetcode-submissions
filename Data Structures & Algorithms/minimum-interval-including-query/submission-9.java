class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        List<List<Integer>> events = new ArrayList<>();
        int n = intervals.length;
        int size = queries.length;
        for(int i=0;i<n;i++)
        {
            events.add(Arrays.asList(intervals[i][0],0,i));
            events.add(Arrays.asList(intervals[i][1],2,i));
        }
        for(int i=0;i<queries.length;i++)
        {
            events.add(Arrays.asList(queries[i],1,i));
        }
        int ans[] = new int[size];
        events.sort((a,b) -> {
        int cmp = Integer.compare(a.get(0), b.get(0));
        if (cmp != 0) return cmp;
        return Integer.compare(a.get(1), b.get(1));
    });
        PriorityQueue<Integer> queue = new PriorityQueue<>((i,j) -> (Integer.compare(intervals[i][1]-intervals[i][0],intervals[j][1]-intervals[j][0])));
        int j = 0;
        boolean inactive[] = new boolean[n+1];
        for(int i=0;i<events.size();i++)
        {
            List<Integer> event = events.get(i);
            int time = event.get(0);
            int type = event.get(1);
            int index = event.get(2);
            // System.out.println(time + " " + type + " " + index);
            if(type == 0)
            {
                queue.add(index);
            }
            else if(type == 2)
            {
                inactive[index] = true;
            }
            else{
                while(!queue.isEmpty() && inactive[queue.peek()]){
                    queue.poll();
                }
                // System.out.println(queue.peek());

                if(!queue.isEmpty()) ans[index]=intervals[queue.peek()][1]-intervals[queue.peek()][0]+1;
                else ans[index]=-1;

                // System.out.println(ans[index]);
            }
        }
        return ans;
    }
}
