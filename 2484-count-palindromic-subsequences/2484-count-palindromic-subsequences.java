
class Solution {
    public int countPalindromes(String s) {
        int n = s.length();
        int mod = 1000000007;

        long[][] left = new long[n][100];
        long[][] right = new long[n][100];

        long[] freq = new long[10];

        for (int i = 0; i < n; i++) {

            if (i > 0) {
                for (int j = 0; j < 100; j++) {
                    left[i][j] = left[i - 1][j];
                }
            }

            int d = s.charAt(i) - '0';

            for (int j = 0; j < 10; j++) {
                left[i][d * 10 + j] += freq[j];
            }

            freq[d]++;
        }

        freq = new long[10];

        for (int i = n - 1; i >= 0; i--) {

            if (i < n - 1) {
                for (int j = 0; j < 100; j++) {
                    right[i][j] = right[i + 1][j];
                }
            }

            int d = s.charAt(i) - '0';

            for (int j = 0; j < 10; j++) {
                right[i][j * 10 + d] += freq[j];
            }

            freq[d]++;
        }

        long ans = 0;

        for (int i = 2; i < n - 2; i++) {

            for (int a = 0; a < 10; a++) {
                for (int b = 0; b < 10; b++) {

                    ans += left[i - 1][a * 10 + b]
                         * right[i + 1][b * 10 + a];

                    ans %= mod;
                }
            }
        }

        return (int) ans;
    }
}