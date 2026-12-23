class Solution {
    public String minWindow(String s, String t) {
        if(t.length() == 0 || s.length() < t.length()) return "";
        int[] hash = new int[128];
        for(char c : t.toCharArray()){
            hash[c]++;
        }
        int i = 0, j = 0, len = Integer.MAX_VALUE;
        int startIdx = 0,  cnt = 0;
        while(j < s.length()){
            char c = s.charAt(j);
            if(hash[c] > 0) cnt++;
            hash[c]--;
            while(cnt == t.length()){
                int subLen = j - i + 1;
                if(len > subLen){
                    len = subLen;
                    startIdx = i;
                }
                char l = s.charAt(i);
                hash[l]++;
                if(hash[l] > 0) cnt--;
                i++;
            }
            j++;
        }
        return len == Integer.MAX_VALUE
                ? ""
                : s.substring(startIdx, startIdx + len);
    }
}