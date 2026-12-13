class Solution {
    public boolean isAnagram(String s, String t) {
        var charCount = new CharCount(s);
        return charCount.checkAnagram(t);
    }
}

class CharCount {

    int[] charCount;
    int totalCharacters;

    CharCount(String s) {
        this.charCount = this.createCharCount(s);
        this.totalCharacters = s.length();
    }

    private int[] createCharCount(String s){
        var charCount = new int[26];
        for(int i=0; i<s.length(); i++){
            var c = s.charAt(i);
            charCount[c-'a']++;
        }
        return charCount;
    }

    public boolean checkAnagram(String s){
        if(this.totalCharacters != s.length()){
            return false;
        }
        var charCountCompareString = this.createCharCount(s);
        return Arrays.equals(this.charCount, charCountCompareString);
    }

}
