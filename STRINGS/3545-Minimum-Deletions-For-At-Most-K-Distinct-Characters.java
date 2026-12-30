// Problem Number: 3545
// Problem Name: Minimum Deletions For At Most K Distinct Characters
// Difficulty: Easy
// Topic: String
// Problem Link: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
// Time Complexity: O(n²)
// Space Complexity: O(n)

class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>map=new HashMap<>();
        int min=Integer.MAX_VALUE;
        for(char c : s.toCharArray())
        {
            map.put(c,map.getOrDefault(c,0)+1);
        }
        if(map.size()<=k)return 0;
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int ans = 0;
        while (list.size() > k) {
            ans += list.get(0);
            list.remove(0);
        }
        return ans;
    }
}