// Problem Number: 540
// Problem Name: Single Element In A Sorted Array
// Difficulty: Medium
// Topic: Array
// Problem Link: https://leetcode.com/problems/single-element-in-a-sorted-array/
// Time Complexity: O(n²)
// Space Complexity: O(n)

class Solution {
    public int singleNonDuplicate(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x : nums)
        {
            map.put(x,map.getOrDefault(x,0)+1);
        }
        for(int key : map.keySet())
        {
            if(map.get(key)==1)
            {
                return key;
            }
        }
        return -1;
    }
}