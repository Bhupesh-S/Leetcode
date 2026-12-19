class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder res=new StringBuilder();
        for(String w:words){
            res.append(w);
            if(s.equals(res.toString()))
                return true;
            if (res.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
}