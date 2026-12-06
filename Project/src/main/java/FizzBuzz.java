public class FizzBuzz {

    private static final String FIZZ_BUZZ = "FizzBuzz";

    public static String convert(int number) {
        if (isMultipleOf(number, 15)) {
            return FIZZ_BUZZ;
        }
        return String.valueOf(number);
    }

    private static boolean isMultipleOf(int number, int divisor) {
        return number % divisor == 0;
    }
    
}
