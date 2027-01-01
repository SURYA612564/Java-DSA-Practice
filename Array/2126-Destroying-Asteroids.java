// Problem Number: 2126
// Problem Name: Destroying Asteroids
// Difficulty: Medium
// Topic: Array
// Problem Link: https://leetcode.com/problems/destroying-asteroids/
// Time Complexity: O(n log n)
// Space Complexity: O(1)

class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        Arrays.sort(asteroids);
        long sum=mass;
        for(int x : asteroids)
        {
            if(x>sum)return false;
            sum+=x;
        }
        return true;
        
    }
}