public class Solution3 {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) { // check if the current string starts with the prefix
                prefix = prefix.substring(0, prefix.length() - 1);// reduce till find the match prefix
                if (prefix.isEmpty()) return "";// if the prefix is empty, return empty string
            }
        }
        return prefix;
    }
    public static void main(String[] args) {
        Solution3 sol = new Solution3();
        String[] strs1 = {"flower","flow","flight"};
        System.out.println(sol.longestCommonPrefix(strs1)); // "fl"
        String[] strs2 = {"dog","racecar","car"};
        System.out.println(sol.longestCommonPrefix(strs2)); // ""


}
}