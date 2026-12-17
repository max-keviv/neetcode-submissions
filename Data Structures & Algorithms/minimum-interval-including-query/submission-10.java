class Solution {
    class SegmentTree {
        int size;
        int tree[];
        int lazy[];
        public SegmentTree(int n){
            tree = new int[4*n];
            lazy = new int[4*n];
            size=n;
            Arrays.fill(tree,Integer.MAX_VALUE);
            Arrays.fill(lazy,Integer.MAX_VALUE);
        }
        public void update(int treeIdx, int low, int high, int start, int end, int val)
        {
            propagate(treeIdx);
            if(high < start || low > end) return;

            if(start <= low && high <= end) {
                lazy[treeIdx] = Math.min(lazy[treeIdx],val);
                propagate(treeIdx);
                return;
            }

            int mid = (low + high)/2;

            update(2*treeIdx+1,low,mid,start,end,val);
            update(2*treeIdx+2,mid+1,high,start,end,val);

            tree[treeIdx] = Math.min(tree[2*treeIdx+1],tree[2*treeIdx+2]);

        }
        public void propagate(int treeIdx){
            if(lazy[treeIdx] != Integer.MAX_VALUE){
                tree[treeIdx] = Math.min(tree[treeIdx],lazy[treeIdx]);
                int left = 2*treeIdx+1;
                int right = 2*treeIdx+2;
                if(left < 4*size) lazy[left] = Math.min(lazy[left],lazy[treeIdx]);
                if(right < 4*size) lazy[right] = Math.min(lazy[right],lazy[treeIdx]);
            }
            lazy[treeIdx] = Integer.MAX_VALUE;
        }
        public int query(int treeIdx, int start, int end, int idx){
            propagate(treeIdx);
            if(start == end) return tree[treeIdx];
            int mid = (start + end)/2;
            if(start <= idx && idx <= mid) return query(2*treeIdx+1,start,mid,idx);
            if(mid+1 <= idx && idx <= end) return query(2*treeIdx+2,mid+1,end,idx);
            return -1;
        }

    }
    public int[] minInterval(int[][] intervals, int[] queries) {
        
        int n = intervals.length;
        int querySize = queries.length;

        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<n;i++){
            set.add(intervals[i][0]);
            set.add(intervals[i][1]);
        }
        for(int i=0;i<querySize;i++)
            set.add(queries[i]);
        List<Integer> points = new ArrayList<>(set);
        points.sort((a,b) -> Integer.compare(a,b));
        Map<Integer,Integer> compressed = new HashMap<>();
        for(int i=0;i<points.size();i++)
            compressed.put(points.get(i),i);
        SegmentTree segTree = new SegmentTree(points.size());
        for(int i=0;i<intervals.length;i++)
        {
            int start = compressed.get(intervals[i][0]);
            int end = compressed.get(intervals[i][1]);
            int len = intervals[i][1] - intervals[i][0]+1;
            segTree.update(0,0,points.size(),start,end,len);
        }
        int ans[] = new int[querySize];
        for(int i=0;i<querySize;i++)
        {
            int compressedQuery = compressed.get(queries[i]);
            ans[i] = segTree.query(0,0,points.size(),compressedQuery);
            ans[i] = ans[i] == Integer.MAX_VALUE ? -1 : ans[i];
        }
        return ans;
    }
}
