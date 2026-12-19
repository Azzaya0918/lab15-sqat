package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: нэг нь 0")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-6, calc.multiply(-2, 3));
    }

    @Test
    @DisplayName("multiply: хоёулаа сөрөг")
    void multiplyBothNegative() {
        assertEquals(6, calc.multiply(-2, -3));
    }

    @Test
    @DisplayName("divide: энгийн тохиолдол")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт (эерэг)")
    void divideTruncatesPositive() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт (сөрөг)")
    void divideTruncatesNegative() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: хуваагдагч 0")
    void divideZeroNumerator() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад алдаа шидэх")
    void divideByZeroThrows() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
        assertEquals("0-д хуваах боломжгүй", ex.getMessage());
    }

    @Test
    @DisplayName("percentOf: энгийн тохиолдол")
    void percentOfBasic() {
        assertEquals(50.0, calc.percentOf(1, 2));
    }

    @Test
    @DisplayName("percentOf: хуваагч 0")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(5, 0));
    }
}
