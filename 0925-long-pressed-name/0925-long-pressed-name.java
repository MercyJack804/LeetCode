class Solution {
    public boolean isLongPressedName(String name, String typed) {

        int i = 0, j = 0;

        while (i < name.length() && j < typed.length()) {

            if (name.charAt(i) == typed.charAt(j)) {
                i++;
                j++;
            } else if (j > 0 && typed.charAt(j) == typed.charAt(j - 1)) {
                j++;
            } else {
                return false;
            }
        }

        // Name still has characters left
        if (i != name.length()) {
            return false;
        }

        // Remaining typed characters must be repeats
        while (j < typed.length()) {
            if (typed.charAt(j) != typed.charAt(j - 1)) {
                return false;
            }
            j++;
        }

        return true;
    }
}