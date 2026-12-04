// Problem Number: 78
// Problem Name: Subsets
// Difficulty: Medium
// Topic: Array
// Problem Link: https://leetcode.com/problems/subsets/
// Time Complexity: O(1)
// Space Complexity: O(n)

class Solution {
    List<List<Integer>>list=new ArrayList<>();
    List<Integer>slist=new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        solve(nums,0,new ArrayList<>());
        return list;
    }
    void solve(int nums[],int index,List<Integer>slist)
    {
        if(index==nums.length)
        {
            list.add(new ArrayList<>(slist));
            return;
        }
        slist.add(nums[index]);
        solve(nums,index+1,slist);
        slist.remove(slist.size()-1);
        solve(nums,index+1,slist);
    }
}