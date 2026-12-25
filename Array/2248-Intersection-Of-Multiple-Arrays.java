// Problem Number: 2248
// Problem Name: Intersection Of Multiple Arrays
// Difficulty: Easy
// Topic: Array
// Problem Link: https://leetcode.com/problems/intersection-of-multiple-arrays/
// Time Complexity: O(n³)
// Space Complexity: O(n²)

class Solution {
    public List<Integer> intersection(int[][] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>map=new HashMap<>();
        List<Integer>list=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<nums[i].length;j++)
            {
                map.put(nums[i][j],map.getOrDefault(nums[i][j],0)+1);
            }
        }
        for(int key : map.keySet())
        {
            if(map.get(key)==n)list.add(key);
        }
        Collections.sort(list);
        return list;
       
    
    }
}