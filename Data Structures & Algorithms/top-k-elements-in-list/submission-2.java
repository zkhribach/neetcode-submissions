class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> encounters = new HashMap<>();
        int[] arr = new int[k];
        
        for (int i = 0; i < nums.length; i++) {
            encounters.merge(nums[i],1,Integer::sum);
        }
        System.out.println(encounters);
        
        
        List<Integer> mykeys = new ArrayList<>(encounters.keySet());
        List<Integer> myvalues = new ArrayList<>(encounters.values());
        for (int j = 0; j < k; j++){
            int indexs = myvalues.indexOf(Collections.max(encounters.values()));
            arr[j] = mykeys.get(indexs);
            encounters.remove(mykeys.get(indexs));
            mykeys.remove(indexs);
            myvalues.remove(indexs);
        }
        return arr;
        
    }

}