// Problem Number: 2215
// Problem Name: Find The Difference Of Two Arrays
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/find-the-difference-of-two-arrays/
// Time Complexity: O(n³)
// Space Complexity: O(n)

class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        Set<Integer>list1=new HashSet<>();
        Set<Integer>list2=new HashSet<>();
        for(int x : nums1)list1.add(x);
        for(int x : nums2)list2.add(x);
        List<List<Integer>>ans=new ArrayList<>();
        List<Integer>slist=new ArrayList<>();
        for(int y : list1)
        {
            if(!list2.contains(y))slist.add(y);
        }
        ans.add(slist);
        List<Integer>s1list=new ArrayList<>();
        for(int y : list2)
        {
            if(!list1.contains(y))s1list.add(y);
        }
        ans.add(s1list);
        return ans;

    }
}