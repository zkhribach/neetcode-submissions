class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,Integer> encounters = new HashMap<>();
        List<List<String>> anagrams = new ArrayList<>();
        int j = 0;
        for (int i = 0; i< strs.length; i++){
            String str = strs[i];
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            if (!encounters.containsKey(sorted)){
                encounters.put(sorted,j);
                ArrayList<String> temp = new ArrayList<>();
                temp.add(str);
                anagrams.add(temp);
                j++;
            }else{
                int idx = encounters.get(sorted);
                anagrams.get(idx).add(str);
            }
        }
        return anagrams;
    }
}
