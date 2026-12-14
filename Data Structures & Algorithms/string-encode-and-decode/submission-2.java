class Solution {
    List<Integer> size = new ArrayList<>();
    public String encode(List<String> strs) {
        for (String str : strs){
            size.add(str.length());
        }
        
        //System.out.println(size);
        return String.join("", strs);
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        int conteur = 0;

        for(int s : size){
            strs.add(str.substring(conteur,s + conteur));
            conteur += s;
        }

        return strs;
    }
}
