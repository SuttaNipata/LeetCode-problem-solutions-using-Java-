class Solution {
    public int lengthOfLastWord(String s) {
        int count = 0;
        for(int i = deleteLastBlank(s); i >= 0; i--){
            if(s.charAt(i) == (' ')){
                break;
            }
            else count++;
        }
        return count;
        
    }

    public int deleteLastBlank(String s){
        int index = s.length()-1;

        for(int i = s.length()-1; i >= 0; i--){
            if(s.charAt(i) == (' ')){
                index--;
            }
            else break;
        }
        return index;
    }
}