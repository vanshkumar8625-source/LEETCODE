class Solution {
    static int digitsum ( int num ){
        num = Math.abs(num);
            int sum =0 ;
        while ( num >0){
            sum += num %10;
            num = num /10;
        }
        return sum ;
        }
     public long countPairs(int[] nums, int d){
        HashMap < Integer , Integer > mp = new HashMap <>();
         long count =0 ; 
         for ( int j =0 ; j< nums.length  ;j++){
             int i= j- Math.max(d,1);
             if (i>=0){
                 int sum =digitsum( nums[i]);
                 mp.put( sum , mp.getOrDefault( sum , 0)+1);
             }
                 int currentsum =digitsum( nums[j]);
             count += mp .getOrDefault( currentsum , 0);
             
         }
         return count ;
     }
    
}