class Solution {
    public String longestCommonPrefix(String[] strs) {
        StringBuilder sb = new StringBuilder();
        if(strs.length == 1){
            return strs[0];
        }
        if(strs.length == 0){
            return "";
        }
        Arrays.sort(strs);
  
        String first = strs[0];
        String last = strs[strs.length-1];

        int left = 0;
        int right =0;
        while(left<first.length() && right<last.length()){
            if(first.charAt(left) != last.charAt(right)){
                break;
            }
            sb.append(first.charAt(left));
            left++;
            right++;
        }
        return sb.toString();
    }
}