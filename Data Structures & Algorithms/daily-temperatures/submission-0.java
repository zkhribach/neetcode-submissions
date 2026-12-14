class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> storeTemps = new Stack<>();
        int[] result = new int[temperatures.length];
        for (int i = 0; i<temperatures.length;i++){
            while (!storeTemps.isEmpty() && temperatures[i] > storeTemps.peek()[0]) {
                int[] pair = storeTemps.pop();
                result[pair[1]] = i - pair[1];
            }
            storeTemps.push(new int[]{temperatures[i], i});
        }
        return result;
    }
}
