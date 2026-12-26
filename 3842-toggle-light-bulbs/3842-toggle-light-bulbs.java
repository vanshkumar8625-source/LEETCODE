class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int[] status = new int[101];

        for (int i = 0; i < bulbs.size(); i++) {
            int bulb = bulbs.get(i);
            status[bulb] = 1 - status[bulb];
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < status.length; i++) {
            if (status[i] == 1) {
                ans.add(i);
            }
        }

        return ans;
    }
}