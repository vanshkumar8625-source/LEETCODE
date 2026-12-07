class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<>();

        for(int i = 0;i < num.length(); i++){
            int CD = num.charAt(i) - '0';
            while (!st.isEmpty() && st.peek() > CD && k > 0){
                st.pop();
                k--;
            }
            st.push(CD);
        }
        while(k > 0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        String ans = "";

        while(!st.isEmpty()){
            ans = st.pop() + ans;
        }
        int j = 0;

        while(j < ans.length() && ans.charAt(j) == '0'){
            j++;
        }
        ans = ans.substring(j);

        if(ans.length() == 0){
            return "0";
        }
        return ans;
    }
}