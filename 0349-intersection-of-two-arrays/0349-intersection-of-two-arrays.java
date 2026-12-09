class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer>map= new HashMap<>();
        for(int i=0;i<nums1.length;i++){
            map.put(nums1[i],map.getOrDefault(0,nums1[i])+1);
        }
      ArrayList<Integer>list = new ArrayList<>();
      for(int num:nums2){
        if(map.containsKey(num)){
            list.add(num);
            map.remove(num);
        }
      }
      int[]ans= new int[list.size()];
      for(int i=0;i<list.size();i++){
        ans[i]=list.get(i);
      }
      return ans;
        
    }
}