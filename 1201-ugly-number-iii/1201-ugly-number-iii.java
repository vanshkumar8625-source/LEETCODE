class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2000000000L;
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);
        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = mid / a + mid / b + mid / c;
            count = count - mid / ab - mid / bc - mid / ac;
            count = count + mid / abc;
            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return (int) low;
    }

    public long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    public long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

}