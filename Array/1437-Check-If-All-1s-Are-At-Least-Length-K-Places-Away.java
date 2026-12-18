// Problem Number: 1437
// Problem Name: Check If All 1s Are At Least Length K Places Away
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/check-if-all-1s-are-at-least-length-k-places-away/
// Time Complexity: O(n³)
// Space Complexity: O(n)

class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        if(k==0)return true;
        List<Integer>list=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==1)list.add(i);
        }
        for(int i=0;i<list.size()-1;i++)
        {
            for(int j=i+1;j<list.size();j++)
            {
            if(Math.abs(list.get(i)-list.get(j))<=k)return false;
            }
        }
        return true;
    }
}