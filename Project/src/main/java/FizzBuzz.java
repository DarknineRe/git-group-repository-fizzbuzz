public class FizzBuzz {
    public static String convert(int number) {
        if (number % 5 == 0) {
            return "Buzz";
        }

        return Integer.toString(number);

    private static final String FIZZ = "Fizz";

    public static String convert(int number) {
        if (isMultipleOf(number, 3)) {
            return FIZZ;
        }
        return String.valueOf(number);
    }

    private static boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }
}