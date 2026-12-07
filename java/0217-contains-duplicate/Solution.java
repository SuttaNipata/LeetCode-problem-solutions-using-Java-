class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>(); //Set은 중복을 자동으로 제거해줌
        for(int n : nums){
            set.add(n);
        }

        if(nums.length == set.size()){
            return false;
        }
        else return true;
    }
}