class Solution {
    public int minDeletion(String s, int k) {
        int[]freq= new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
            
        }        
        Arrays.sort(freq);
        HashSet<Character>set= new HashSet<>();
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
        }
        int d= set.size()-k;
        if(d<=0){
            return 0;
        }
        int deletions=0;
        for(int i=0;i<26&&d>0;i++){
            if(freq[i]>0){
                deletions+=freq[i];
                d--;
            }
        }
        return deletions;
        
    }
}