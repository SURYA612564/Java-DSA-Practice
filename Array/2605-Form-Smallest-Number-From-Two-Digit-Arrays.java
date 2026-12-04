// Problem Number: 2605
// Problem Name: Form Smallest Number From Two Digit Arrays
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/form-smallest-number-from-two-digit-arrays/
// Time Complexity: O(n³)
// Space Complexity: O(1)

class Solution {
    public int minNumber(int[] nums1, int[] nums2) {
        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;
        int min=Integer.MAX_VALUE;
        for(int x : nums1)
        {
            for(int y : nums2)
            {
                if(x==y)
                {
                   min=Math.min(min,x);
                }
            }
        }
        if(min!=Integer.MAX_VALUE)return min;
        for(int x : nums1)
        {
            min1=Math.min(min1,x);
        }
        for(int x : nums2)
        {
            min2=Math.min(min2,x);
        }
      return Math.min(min1 * 10 + min2 , min2 * 10 + min1);
    }
}