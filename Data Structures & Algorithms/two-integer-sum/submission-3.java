class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        //If multiple elements last occurence of element will be updated with last occured index
        HashMap<Integer, Integer> tm = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            tm.put(nums[i],i);
        }

        for(int i = 0; i<nums.length; i++){
            int key = target-nums[i];
            if(tm.containsKey(key)){
                int j = tm.get(key);
                if(i!=j){
                    if(i<j){
                        res[0]=i;
                        res[1]=j;
                    }else{
                        res[0]=j;
                        res[1]=i;
                    }
                    return res;

                }
            }
        }
        return new int[0];
    }
}
