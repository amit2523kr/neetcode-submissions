class Solution {

    public boolean isPalindrome(String s){
        
        for(int i=0;i<s.length()/2;i++){
            if(s.charAt(i)!=s.charAt(s.length()-1-i)){
                return false;
            }
        }
        return true;
    }
    public String longestPalindrome(String s) {
        if(s.length()<=1) return s;
        String res="";
        int maxLength=1;
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<=s.length();j++){
                if(isPalindrome(s.substring(i,j))){
                    if(maxLength<(j-i+1)){
                        maxLength=j-i+1;
                        res=s.substring(i,j);
                    }
                }
            }
        }
        return res;
    }
}
