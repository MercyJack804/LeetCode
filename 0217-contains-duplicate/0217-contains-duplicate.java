class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> a = new HashSet<Integer>();
        for(int num : nums){
            if(!a.add(num)){
                return true;
            }
        }
        return false;
    }
}