import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {
    @Test
    void shouldReturnBuzzForMultiplesOf5() {
        assertAll(
                () -> assertEquals("Buzz", FizzBuzz.convert(5)),
                () -> assertEquals("Buzz", FizzBuzz.convert(10)),
                () -> assertEquals("Buzz", FizzBuzz.convert(20))
        );
    }

    @Test
    void shouldReturnNumberForNonMultiplesOf5() {
        assertEquals("7", FizzBuzz.convert(7));
    }

    @Test
    void shouldReturnFizzForMultiplesOf3() {
        assertAll(
                () -> assertEquals("Fizz", FizzBuzz.convert(3)),
                () -> assertEquals("Fizz", FizzBuzz.convert(6)),
                () -> assertEquals("Fizz", FizzBuzz.convert(99))
        );
    }
}