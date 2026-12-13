class Solution {
    public boolean isAnagram(String s, String t) {
        var charCount = new CharCount(s);
        return charCount.checkAnagram(t);
    }
}

class CharCount {

    int[] charCount;

    CharCount(String s) {
        this.charCount = this.createCharCount(s);
    }

    private int[] createCharCount(String s){
        var charCount = new int[26];
        Arrays.fill(charCount, 0);
        for(char c: s.toCharArray()) {
            charCount[c-'a']++;
        }
        return charCount;
    }

    public boolean checkAnagram(String s){
        var charCountCompareString = this.createCharCount(s);
        return Arrays.equals(this.charCount, charCountCompareString);
    }

}
