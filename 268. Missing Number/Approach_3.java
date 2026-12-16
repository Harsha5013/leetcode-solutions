class Solution {
    public int missingNumber(int[] nums) {
        int [] arr2 = new int[nums.length+1];
        Arrays.fill(arr2,0);
        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++){
                arr2[nums[i]] = 1;
        }
        for(int i = 0; i < arr2.length; i++) {
            if(arr2[i] == 0) {
                return i;
            }
        }
        return -1;
    }
}