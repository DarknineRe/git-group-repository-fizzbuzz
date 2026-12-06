public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            System.out.println(convert(i));
        }
    }

    static String convert(int number) {
        String result = FizzBuzz.convert(number);
        if (!result.equals(String.valueOf(number))) {
            return result;
        }
        result = Fizz.convert(number);
        if (!result.equals(String.valueOf(number))) {
            return result;
        }
        return Buzz.convert(number);
    }
}
