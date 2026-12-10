class Solution {
    public int xorOperation(int n, int start) {
        int x=0;
        for (int i=0;i<n;i++){
    //    int  str2=start+2
         x=start^x;
         start=start+2;
        }
        return x;
    }
}