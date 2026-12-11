class Solution {
    public boolean isPalindrome(String a) {
        //String a =s.replaceAll("\\s+", "");
        int i = 0, j = a.length() - 1;
        while(i < j){
            if(!Character.isLetterOrDigit(a.charAt(i))){
                i++;
                continue;
            }
            if(!Character.isLetterOrDigit(a.charAt(j))){
                j--;
                continue;
            }
            if(Character.toLowerCase(a.charAt(i)) != Character.toLowerCase(a.charAt(j))) return false;
            i++;
            j--;
        }
        return true;
    }
}
