class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> map1 = new HashMap<>();
        HashMap<Integer,Integer> map2 = new HashMap<>();
        for(int i = 0; i < nums1.length; i++){
            map1.put(nums1[i] , 1);
        }
        for(int i = 0; i < nums2.length; i++){
            map2.put(nums2[i] , 1);
        }
        for(int key : map1.keySet()){
            if(map2.containsKey(key)){
                ans.add(key);
            }
        }
        int[] result = new int[ans.size()];

        for(int i = 0; i < ans.size(); i++){
            result[i] = ans.get(i);
        }
        return result;
    }
}  