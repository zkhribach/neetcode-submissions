class Solution {
    public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        int i = 0;
        int counter = 1;
        int max = 1;
        if (nums.length == 0) return 0; 
        while (i < nums.length - 1){
            if (nums[i + 1] == nums[i]){
                i++;
                continue;
            } else if (nums[i + 1] == nums[i] + 1){
                counter++;
            } else{
                max = Math.max(counter, max);
                counter = 1;
            }
            max = Math.max(counter, max);
            i++;
        }
        return max;
    }
}
