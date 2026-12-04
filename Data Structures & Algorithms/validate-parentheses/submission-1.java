class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();
        char[] arr = s.toCharArray();
        for(int i = 0; i < s.length(); i++){
            if(arr[i] == ')'){
                if(st.size() == 0 || st.pop() != '(') return false;
            }else if(arr[i] == '}'){
                if( st.size() == 0 || st.pop() != '{') return false;
            }else if(arr[i] == ']'){
                if(st.size() == 0 || st.pop() != '[') return false;
            }else{
                st.push(arr[i]);
            }
        }
        if(st.size() == 0) return true;
        return false;
    }
}
