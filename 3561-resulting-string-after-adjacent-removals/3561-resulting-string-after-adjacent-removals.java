class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ans.length() > 0) {
                char last = ans.charAt(ans.length() - 1);
                if (Math.abs(last - ch) == 1 || Math.abs(last - ch) == 25) {
                    ans.deleteCharAt(ans.length() - 1);
                    continue;
                }
            }
            ans.append(ch);
        }
        return ans.toString();
    }
}
