public class Reversals {
    public static String reverseString(String s) {
        StringBuilder reversed = new StringBuilder();
        for (int i = s.length(); i > 0; i--) {
            reversed.append(s.charAt(i - 1));
        }
        return reversed.toString();
    }
}
