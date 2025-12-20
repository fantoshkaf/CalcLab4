import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import calculator.Calculator;
/**
 * Класс для автотестов
 * Проверяет корректную работу все методов
 *
 * @author Anton Fedyaev
 * @version 1.0
 * @since 27.12.2025
 */
class CalculatorTest {

    //сложение
    @Test
    void testAdd() {
        Calculator calc = new Calculator();
        assertEquals(5, calc.add(2, 3));
    }
    //вычитание
    @Test
    void testSubstract() {
        Calculator calc = new Calculator();
        assertEquals(-1, calc.subtract(2, 3));
    }

    //умножение
    @Test
    void testMultiply() {
        Calculator calc = new Calculator();
        assertEquals(6, calc.multiply(2, 3));
    }
    //деление
    @Test
    void testDivide() {
        Calculator calc = new Calculator();
        assertEquals(1.5, calc.divide(3, 2));
    }

    //деление на 0
    @Test
    void testDivisionByZero() {
        Calculator calc = new Calculator();
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }
}