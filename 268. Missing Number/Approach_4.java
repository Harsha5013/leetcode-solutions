class Solution {
    public int missingNumber(int[] nums) {
        int expectedSum = nums.length*(nums.length+1)/2;
        int originalSum = 0;
        for(int i : nums){
            originalSum += i;
        }
        return expectedSum - originalSum;
    }
}