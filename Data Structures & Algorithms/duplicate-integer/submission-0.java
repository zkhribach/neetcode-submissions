class Solution {
    HashMap<Integer, Integer> encounters = new HashMap<>();
    public boolean hasDuplicate(int[] nums) {
        for (int i : nums){
            if (!encounters.containsKey(i)){
                encounters.put(i,1);
            }else {
                return true;
            }
        }
        return false;
    }
}