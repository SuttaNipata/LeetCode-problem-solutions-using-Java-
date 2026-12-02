class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String removeSpecialCharacters = s.replaceAll("[^a-zA-Z0-9]", "");

        String compareString = "";
        for(int i = removeSpecialCharacters.length()-1; i >= 0; i--){
            compareString += removeSpecialCharacters.charAt(i);
        }
        if(compareString.equals(removeSpecialCharacters)){
            return true;
        }
        else return false;
    }
}