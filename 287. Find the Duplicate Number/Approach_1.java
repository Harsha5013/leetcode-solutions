class Solution {
    public int findDuplicate(int[] nums) {
        Map<Integer,Integer> hashmap = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            if(hashmap.containsKey(nums[i])){
                return nums[i];
            }
            hashmap.put(nums[i],i);
        }
        return -1;
    }
}