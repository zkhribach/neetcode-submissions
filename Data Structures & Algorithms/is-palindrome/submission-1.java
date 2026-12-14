class Solution {
    public boolean isPalindrome(String s) {
        int n = s.length();
        int i =0;
        int j = n - 1;
        while (i < j){
            //if (!Pattern.matches("[a-zA-Z0-9]",s.charAt(j))){
            if (!Character.isLetterOrDigit(s.charAt(j))){
                j--;
                continue;
            }
            //if (!Pattern.matches("[a-zA-Z0-9]",s.charAt(i))){
            if (!Character.isLetterOrDigit(s.charAt(i))){
                i++;
                continue;
            };
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
