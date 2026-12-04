class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        int low=0;
        int res=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            map.put(c,map.getOrDefault(c,0)+1);
            int k=i-low+1;
            while(map.size()<k){
                map.put(s.charAt(low),map.get(s.charAt(low))-1);
                if(map.get(s.charAt(low)) == 0)map.remove(s.charAt(low));
                low++;
                k=i-low+1;
            }
            if(map.size()==k){
                int len=i-low+1;
                res=Math.max(res,len);
            }
        }
        return res==Integer.MIN_VALUE?0:res;
    }
}