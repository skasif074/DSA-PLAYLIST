class Solution {
    public String reverseWords(String s) {
        s=removeSpace(s);
        s=s.trim();
        String rev=reverse(s);
        String word="";
        String test="";
        String sen="";
        for(int j=0;j<s.length();j++){
            if(rev.charAt(j)!=' '){
                word=word+rev.charAt(j);
            }
            else{
                test=reverse(word);
                sen=sen+test+" ";
                word="";
            }
        }
        test=reverse(word);
        sen=sen+test;
        return sen;
    }


    public String reverse(String s){
        String rev="";
        for(int i=s.length()-1;i>=0;i--){
            rev=rev+s.charAt(i);
        }
        return rev;
    }

    public String removeSpace(String s){
        return s.trim().replaceAll(" +"," ");
    }
}