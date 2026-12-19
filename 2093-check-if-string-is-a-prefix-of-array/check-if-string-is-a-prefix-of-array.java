class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String concatenatedString = ""; 
        for(int i=0;i<words.length;i++){
            if(!s.contains(words[i])){
                return false;
            }
            concatenatedString+=words[i];
            if(s.equals(concatenatedString)){
                return true;
            }
        }
        return false;
    }
}