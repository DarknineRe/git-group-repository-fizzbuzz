public class FizzBuzz {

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