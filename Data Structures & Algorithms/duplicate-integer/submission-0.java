class Solution {
    public boolean hasDuplicate(int[] nums) {
        if(nums==null || nums.length==0){
            return false;
        }
        Set<Integer> set = new HashSet<Integer>();
        int i = 0;
        boolean res = false;
        while(i<nums.length){
           if(!set.add(nums[i])){
            res =true;
            break;
           }
            i++;
        }
        return res;
    }
}