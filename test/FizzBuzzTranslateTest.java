import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTranslateTest {

    @Test
    void testFizz() {
        assertEquals("Fizz", FizzBuzzTranslate.Translate(9));
    }
    @Test
    void testFizz01() {
        assertEquals("Fizz", FizzBuzzTranslate.Translate(13));
    }


    @Test
    void testBuzz() {
        assertEquals("Buzz", FizzBuzzTranslate.Translate(5));
    }

    @Test
    void testBuzz01() {
        assertEquals("Buzz", FizzBuzzTranslate.Translate(52));
    }

    @Test
    void testFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzzTranslate.Translate(15));
    }

    @Test
    void testFizzBuzz01() {
        assertEquals("FizzBuzz", FizzBuzzTranslate.Translate(53));
    }

    @Test
    void testNormalNumber() {
        assertEquals("hai", FizzBuzzTranslate.Translate(2));
    }
    @Test
    void testNormalNumber01() {
        assertEquals("hai mươi sáu", FizzBuzzTranslate.Translate(26));
    }
}