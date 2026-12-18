
class Solution {
    public int trailingZeroes(int n) {
        int trailingzeros =0;
        while(n>=5){
            n/=5;
            trailingzeros+=n;
        }
        return trailingzeros;
    }
}
