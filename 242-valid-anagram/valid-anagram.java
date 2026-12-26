class Solution {
    public boolean isAnagram(String s, String t) {
        char[] s1=s.toCharArray();
        char[] s2=t.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);
        String s11=new String(s1);
        String s22=new String(s2);
        if(s11.equals(s22)){
            return true;
        }
        return false;
    }
}