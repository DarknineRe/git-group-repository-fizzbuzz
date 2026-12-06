import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {
    @Test
    void shouldReturnFizzForMultiplesOf3() {
        assertAll(
                () -> assertEquals("Fizz", Fizz.convert(3)),
                () -> assertEquals("Fizz", Fizz.convert(6)),
                () -> assertEquals("Fizz", Fizz.convert(99))
        );
    }

    @Test
    void shouldReturnBuzzForMultiplesOf5() {
        assertAll(
                () -> assertEquals("Buzz", Buzz.convert(5)),
                () -> assertEquals("Buzz", Buzz.convert(10)),
                () -> assertEquals("Buzz", Buzz.convert(20))
        );
    }
    
    @Test
    void shouldReturnFizzBuzzForMultiplesOf3And5() {
        assertAll(
            () -> assertEquals("FizzBuzz", FizzBuzz.convert(15)),
            () -> assertEquals("FizzBuzz", FizzBuzz.convert(30)),
            () -> assertEquals("FizzBuzz", FizzBuzz.convert(90))
       );
    }

    @Test
    void shouldReturnMainFizzBuzzValues() {
        assertAll(
            () -> assertEquals("FizzBuzz", Main.convert(15)),
            () -> assertEquals("Fizz", Main.convert(3)),
            () -> assertEquals("Buzz", Main.convert(5))
        );
    }
 }
