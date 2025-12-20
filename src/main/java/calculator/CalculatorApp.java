package calculator;

import java.util.Scanner;

/**
 * Простой калькулятор для работы с дробными числами.
 * Поддерживает сложение, вычитание, умножение и деление.
 * Результат выводится с точностью до 4 знаков после запятой.
 *
 * @author Anton Fedyaev
 * @version 3.0
 * @since 20.12.2025
 */
public class CalculatorApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        double num1, num2, res;
        char math;

        try {
            System.out.print("Введите первое число: ");
            num1 = scanner.nextDouble();

            System.out.print("Введите второе число: ");
            num2 = scanner.nextDouble();
        } catch (Exception e) {
            System.out.println("Ошибка: введено не число!");
            return;
        }

        try {
            System.out.print("Введите нужную операцию(+,-,*,/): ");
            math = scanner.next().charAt(0);
        } catch (Exception e) {
            System.out.println("Ошибка: вводить можно только + - * /");
            return;
        }
        scanner.close();

        switch (math) {
            case '+': {
                res = calculator.add(num1, num2);
                break;
            }
            case '-': {
                res = calculator.subtract(num1, num2);
                break;
            }
            case '*': {
                res = calculator.multiply(num1, num2);
                break;
            }
            case '/': {
                res = calculator.divide(num1, num2);
                break;
            }
            default: {
                System.out.println("Неизвестная операция");
                return;
            }
        }

        System.out.printf("Результат: %.4f%n", res);

    }
}
