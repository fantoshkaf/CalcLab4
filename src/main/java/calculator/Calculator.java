package calculator;
/**
 * Класс для выполнения базовых арифметических операций.
 * Поддерживает сложение, вычитание, умножение и деление.
 *
 * @author Anton Fedyaev
 * @version 3.0
 * @since 20.12.2025
 */
public class Calculator {

    /**
     * Выполняет сложение двух чисел.
     *
     * @param a первое число
     * @param b второе число
     * @return сумма a и b
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Выполняет вычитание второго числа из первого.
     *
     * @param a первое число (уменьшаемое)
     * @param b второе число (вычитаемое)
     * @return разность a и b
     */
    public double subtract(double a, double b) {
        return a - b;
    }
    /**
     * Выполняет умножение двух чисел.
     *
     * @param a первое число
     * @param b второе число
     * @return произведение a и b
     */
    public double multiply(double a, double b) {
        return a * b;
    }
    /**
     * Выполняет деление первого числа на второе.
     *
     * @param a первое число (делимое)
     * @param b второе число (делитель)
     * @return частное a и b
     * @throws ArithmeticException если делитель равен нулю
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return a / b;
    }
}