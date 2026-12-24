class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];

        for(int i = 0; i < s.length(); i++){
            count[s.charAt(i) - 'a']++;
        }
        Arrays.sort(count);
        int ans = 0;
        for(int i = 0; i < 26-k; i++){
            ans = ans + count[i];
        }
        return ans;
    }
}