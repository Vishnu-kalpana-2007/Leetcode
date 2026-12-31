class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int n=chars.length();
        int res=0;
        char ch;
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<word.length();i++){
            ch=word.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int i=0;i<n;i++){
            ch=chars.charAt(i);
            int x=map.getOrDefault(ch,0);
            res+=Math.min(x,limits[i]);
        }
        return res;
    }
}