public class Solution {
    int[] getSmallestIdxonLeft(int[] A, int n){
        int[] ret = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && A[st.peek()] >= A[i]){
                st.pop();
            }
            if(st.isEmpty()) ret[i] = -1;
            else{
                ret[i] = st.peek();
            }
            st.push(i);
        }
        return ret;
    }
    int[] getSmallestIdxOnRight(int[] A, int n){
        int[] ret = new int[n];
        Stack<Integer> st = new Stack<>();
        for(int i = n -1 ; i >= 0 ; i--){
            while(!st.isEmpty() && A[st.peek()]  > A[i]){
                st.pop();
            }
            if(st.isEmpty()) ret[i] = n;
            else ret[i] = st.peek();
            st.push(i);
        }
        return ret;
    }
    public int largestRectangleArea(int[] A) {
        int n = A.length;
        if(n == 1) return A[0];
        int [] p = getSmallestIdxonLeft(A, n);
        int [] q = getSmallestIdxOnRight(A, n);
        int ans = Integer.MIN_VALUE;
        for(int i = 0; i < n; i++){
            ans = Math.max(ans, A[i] * (q[i] - p[i] - 1));
        }
        return ans;
    }
}
