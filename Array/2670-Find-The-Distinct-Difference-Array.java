// Problem Number: 2670
// Problem Name: Find The Distinct Difference Array
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/find-the-distinct-difference-array/
// Time Complexity: O(n³)
// Space Complexity: O(n)

class Solution {
    public int[] distinctDifferenceArray(int[] nums) {
        int n=nums.length;
        int ans[]=new int[n];
        int z=0;
        for(int i=0;i<n;i++)
        {
           Set<Integer>prefix=new HashSet<>();
           Set<Integer>suffix=new HashSet<>();
            for(int j=0;j<=i;j++)
            {
                prefix.add(nums[j]);
            }
            for(int k=i+1;k<n;k++)
            {
                suffix.add(nums[k]);
            }
            ans[z]=(prefix.size()-suffix.size());
            z++;
        }
        return ans;
    }
}