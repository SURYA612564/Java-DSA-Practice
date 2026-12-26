// Problem Number: 896
// Problem Name: Monotonic Array
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/monotonic-array/
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public boolean isMonotonic(int[] nums) {
        if(nums.length<2)return true;
       boolean inc=true;
       boolean dec=true;
       for(int i=1;i<nums.length;i++)
       {
        if(!inc && !dec)return false;
        if(nums[i]<nums[i-1])dec=false;
        else if(nums[i]>nums[i-1])inc=false;
       }
       return inc || dec;
    }
}