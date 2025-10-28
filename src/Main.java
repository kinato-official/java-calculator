import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        count();
    }


    static void to_count(List<String> stringNumbers, List<String> actions) {
        if (stringNumbers.isEmpty()) {
            System.out.println("Ошибка: Числа не найдены.");
            return;
        }

        // --- Подготовительный этап ---
        // Используем Double для корректного деления
        List<Double> numbers = new ArrayList<>();
        for (String s : stringNumbers) {
            numbers.add(Double.parseDouble(s));
        }

        for (int i = 0; i < actions.size(); i++) {
            if (actions.get(i).equals("*") || actions.get(i).equals("/")) {
                double left = numbers.get(i);
                double right = numbers.get(i + 1);
                double res;

                if (actions.get(i).equals("*")) {
                    res = multiplication(left, right);
                } else {
                    if (right == 0) {
                        System.out.println("Ошибка: Деление на ноль!");
                        return;
                    }
                    res = division(left, right);
                }

                numbers.set(i, res);
                numbers.remove(i + 1);
                actions.remove(i);
                i--;
            }
        }


        double finalResult = numbers.get(0);
        for (int i = 0; i < actions.size(); i++) {
            double nextNumber = numbers.get(i + 1);
            String action = actions.get(i);

            if (action.equals("+")) {
                finalResult = addition(finalResult, nextNumber);
            } else if (action.equals("-")) {
                finalResult = subtraction(finalResult, nextNumber);
            }
        }

        System.out.println("Результат: " + finalResult);
    }

    static double addition(double a, double b) { return a + b; }
    static double subtraction(double a, double b) { return a - b; }
    static double multiplication(double a, double b) { return a * b; }
    static double division(double a, double b) { return a / b; }

    static void count() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите выражение (например, 51 - 10):");
        String inputLine = scanner.nextLine();

        Pattern pNum = Pattern.compile("\\d+");
        Pattern pAct = Pattern.compile("[+\\-*/]");

        List<String> nums = new ArrayList<>();
        List<String> acts = new ArrayList<>();

        Matcher mNum = pNum.matcher(inputLine);
        Matcher mAct = pAct.matcher(inputLine);

        while (mNum.find()) {
            nums.add(mNum.group());
        }

        while (mAct.find()) {
            acts.add(mAct.group());
        }

        scanner.close();
        to_count(nums, acts);
    }

}