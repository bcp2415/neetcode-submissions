class Solution {
    public boolean isAnagram(String s, String t) {
    
    if (s.length() != t.length()) {
        return false;
    }

    int[] alpha = new int[26];
    for (int i = 0; i < 26; i++) {
        alpha[i] = 0;
    }

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        char d = t.charAt(i);

        alpha[c - 'a']++;
        alpha[d - 'a']--;
    }

    for (int i = 0; i < 26; i++) {
        if (alpha[i] != 0) {
            return false;
        }
    }

    return true;
    }
}
