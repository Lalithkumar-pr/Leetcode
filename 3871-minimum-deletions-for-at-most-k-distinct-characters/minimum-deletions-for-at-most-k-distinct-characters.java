class Solution {
    public int minDeletion(String s, int k) {
        Integer[] cha = new Integer[26];
        Arrays.fill(cha,0);
        for (char ch : s.toCharArray()){
            cha[ch-'a']++;
        } 
        int count=0;
        Arrays.sort(cha,Collections.reverseOrder());
        for(int x : cha){
            if(k<=0){
                count+=x;
            }
            else{
                k--;
            }
            }
        return count;
        
    }
}