class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        Queue<Character> q = new LinkedList<>();
        int maxLen = 0;
        for(char c : s.toCharArray()){
            while(q.contains(c)) q.poll();
            q.add(c);
            maxLen = Math.max(maxLen, q.size());
        }
        return maxLen;
    }
}