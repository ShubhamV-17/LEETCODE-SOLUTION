class Solution {
    public int differenceOfSums(int n, int m) {

        int num1[] = new int[n];
        int num2[] = new int[n];

        int a = 0, b = 0;

        for(int i = 1; i <= n; i++) {
            if(i % m == 0) {
                num1[a] = i;
                a++;
            }
            else {
                num2[b] = i;
                b++;
            }
        }

        int sum1 = 0, sum2 = 0;

        for(int i = 0; i < a; i++) {
            sum1 += num1[i];
        }

        for(int i = 0; i < b; i++) {
            sum2 += num2[i];
        }

        return sum2 - sum1;
    }
}