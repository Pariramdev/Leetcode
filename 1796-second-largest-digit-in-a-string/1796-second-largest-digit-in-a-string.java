class Solution {
    public int secondHighest(String s) {
        HashSet<Integer>set= new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                set.add(ch-'0');
            }
        }
        int max=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int num:set){
            if(num>max){
                max2=max;
                max=num;
            }
            else if(num>max2&&num<max){
                max2=num;
            }
        }
        if(max2==Integer.MIN_VALUE){
            return -1;
        }
        else{
            return max2;
        }

        
        
    }
}