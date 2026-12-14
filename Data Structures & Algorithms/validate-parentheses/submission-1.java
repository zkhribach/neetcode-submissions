class Solution {
    public boolean isValid(String s) {
        List<Character> pile = new ArrayList<>();

        //char[] open = {'{','(','['};
        ArrayList<Character> open = new ArrayList<>(Arrays.asList('{','(','['));
        ArrayList<Character> close = new ArrayList<>(Arrays.asList('}', ')', ']'));

        for (int i = 0; i < s.length(); i++){
            char character = s.charAt(i);
            if (open.contains(character)){
                pile.add(close.get(open.indexOf(character)));
            }else if (!pile.isEmpty() && close.contains(character) && pile.get(pile.size() - 1) == character ){
                pile.remove(pile.size() - 1);
            }else{
                return false;
            }
        }

        return pile.isEmpty();
    }
}
