public class Buzz {
    private static final String BUZZ = "Buzz";

    public static String convert(int number) {
        if (isMultipleOf(number, 5)) {
            return BUZZ;
        }
        return String.valueOf(number);
    }

    private static boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }
}
