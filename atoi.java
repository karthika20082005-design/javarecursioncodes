public class atoi {
    public static int atoii(String s) {
        int i = 0, n = s.length();
        int result = 0;
        boolean negative = false;

        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        if (i < n) {
            if (s.charAt(i) == '-') {
                negative = true;
                i++;
            } else if (s.charAt(i) == '+') {
                i++;
            }
        }

        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';

            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return negative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return negative ? -result : result;
    }

    public static void main(String[] args) {
        String[] test = {"-123", "  -", " 1231231231311133", "-999999999999", "  -0012gfg4"};

        for (String s : test) {
            System.out.println("Input: " + s + " Output: " + atoii(s));
        }
    }
}
