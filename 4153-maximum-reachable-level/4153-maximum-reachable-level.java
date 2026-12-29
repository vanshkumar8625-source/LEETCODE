class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (x < 100) {
            int time;
            if (x < 70) {
                time = fastRate;
            } else {
                time = slowRate;
            }

            if (t >= time) {
                t -= time;
                x++;
            } else {
                break;
            }
        }

        return x;
    }
}