class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> encounters = new HashMap<>();
        int[] arr = new int[k];
        
        for (int num : nums) {
            encounters.merge(num,1,Integer::sum);
        }
        /*List<Integer> mykeys = new ArrayList<>(encounters.keySet());
        List<Integer> myvalues = new ArrayList<>(encounters.values());
        for (int j = 0; j < k; j++){
            int indexs = myvalues.indexOf(Collections.max(encounters.values()));
            arr[j] = mykeys.get(indexs);
            encounters.remove(mykeys.get(indexs));
            mykeys.remove(indexs);
            myvalues.remove(indexs);
        }*/
        /*List<int[]> freq_num = new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry : encounters.entrySet()){
            freq_num.add(new int[] {entry.getValue() , entry.getKey()});
        }
        freq_num.sort((a,b) -> b[0] - a[0]);
        for (int i =0;i<k;i++){
            arr[i]=freq_num.get(i)[1];
        }*/
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->a[0]-b[0]);
        for(Map.Entry<Integer,Integer> entry : encounters.entrySet()){
            pq.offer(new int[] {entry.getValue(),entry.getKey()});
            if (pq.size() > k){
                pq.poll();
            }
        }
        for(int i = 0; i < k ; i++){
            arr[i]=pq.poll()[1];
        }
        return arr;
    }
}