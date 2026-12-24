class Solution {
    public int uniqueLetterString(String s) {
        int n = s.length();
        int[] pre = new int[n];
        Map<Character, Integer> next = new HashMap<>();
        int ans =0;
        for(int i=0; i<n; i++){
            pre[i] = next.getOrDefault(s.charAt(i), -1);
            next.put(s.charAt(i), i);
        }
        next.clear();
        for(int i=n-1; i>=0; i--){
            char ch = s.charAt(i);
            int nxt = next.getOrDefault(ch, n);
            ans += (i - pre[i] ) * (nxt - i);
            next.put(ch, i);
        }
        return ans;
    }
}