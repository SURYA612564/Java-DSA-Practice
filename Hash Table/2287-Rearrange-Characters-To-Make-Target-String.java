// Problem Number: 2287
// Problem Name: Rearrange Characters to Make Target String
// Difficulty: Easy
// Topic: Hash Table
// Problem Link: https://leetcode.com/problems/rearrange-characters-to-make-target-string/
// Time Complexity: O(n³)
// Space Complexity: O(n)

import java.util.HashMap;
class Solution {
    public int rearrangeCharacters(String s, String target) {
        HashMap<Character,Integer>map1=new HashMap<>();
        HashMap<Character,Integer>map2=new HashMap<>();
        for(char ch : s.toCharArray())
        {
            map1.put(ch,map1.getOrDefault(ch,0)+1);
        }
        for(char ch : target.toCharArray())
        {
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        int min=Integer.MAX_VALUE;
        for(char ch : target.toCharArray())
        {
            int x=map1.getOrDefault(ch,0);
            int y=map2.getOrDefault(ch,0);
            min=Math.min(min,(x/y));
        }
        return min;
    }
}