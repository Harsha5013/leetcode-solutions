# 14. Longest Common Prefix

### Difficulty: Easy

## Description
Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".

 
Example 1:


Input: strs = ["flower","flow","flight"]
Output: "fl"


Example 2:


Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.


 
Constraints:


	1 <= strs.length <= 200
	0 <= strs[i].length <= 200
	strs[i] consists of only lowercase English letters if it is non-empty.

## Submission Details
- **Status**: Accepted
- **Runtime**: 1
- **Memory**: 42832000
- **Language**: java

## Code
```java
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
```
