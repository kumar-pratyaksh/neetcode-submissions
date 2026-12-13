class Solution {
    public boolean isAnagram(String s, String t) {
        var sLength = s.length();
        var tLength = t.length();
        if(sLength != tLength){
            return false;
        }
        var charCount = new int[26];
        for(int i=0; i<sLength; i++){
            var c = s.charAt(i);
            charCount[c-'a']++;
        }
        for(int i=0; i<tLength; i++){
            var c = t.charAt(i);
            charCount[c-'a']--;
            if(charCount[c-'a'] < 0){
                return false;
            }
        }
        return true;
    }
}

