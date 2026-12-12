import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class BartjensSolver {

    static ArrayList<String> solutions;

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String fileName = keyboard.nextLine();

        try {

            Scanner input = new Scanner(new File(fileName));

            int problemNumber = 1;

            while (input.hasNextLine()) {

                String line = input.nextLine().trim();

                if (line.equals("=")) {
                    break;
                }

                String digits = line.substring(0, line.length() - 1);

                solutions = new ArrayList<>();

                buildExpressions(digits, 1,
                        "" + digits.charAt(0));
                Collections.sort(solutions);

                System.out.println("Problem " + problemNumber);
                Collections.sort(solutions);
                if (solutions.size() == 0) {

                    System.out.println("  IMPOSSIBLE");

                } else {

                    for (String answer : solutions) {
                        System.out.println("  " + answer + "=");
                    }
                }

                problemNumber++;
            }

            input.close();

        } catch (FileNotFoundException e) {

            System.out.println("File not found.");
        }
    }

    public static void buildExpressions(String digits,
                                        int index,
                                        String current) {

        if (index == digits.length()) {
            if (isValid(current)
                    && evaluate(current) == 2000) {
                solutions.add(current);
            }
            return;
        }

        char digit = digits.charAt(index);

        buildExpressions(digits,
                index + 1,
                current + digit);

        buildExpressions(digits,
                index + 1,
                current + "+" + digit);

        buildExpressions(digits,
                index + 1,
                current + "-" + digit);

        buildExpressions(digits,
                index + 1,
                current + "*" + digit);
    }

    public static boolean isValid(String expression) {

        String[] nums = expression.split("[+\\-*]");

        for (String num : nums) {

            if (num.length() > 1 &&
                    num.startsWith("0")) {

                return false;
            }
        }

        return true;
    }

    public static long evaluate(String expression) {

        ArrayList<Long> values = new ArrayList<>();
        ArrayList<Character> ops = new ArrayList<>();

        String number = "";

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            if (Character.isDigit(ch)) {

                number += ch;

            } else {

                values.add(Long.parseLong(number));
                ops.add(ch);
                number = "";
            }
        }

        values.add(Long.parseLong(number));

        for (int i = 0; i < ops.size(); i++) {

            if (ops.get(i) == '*') {

                long product =
                        values.get(i) * values.get(i + 1);

                values.set(i, product);
                values.remove(i + 1);
                ops.remove(i);

                i--;
            }
        }

        long answer = values.get(0);

        for (int i = 0; i < ops.size(); i++) {

            if (ops.get(i) == '+') {

                answer += values.get(i + 1);

            } else {

                answer -= values.get(i + 1);
            }
        }

        return answer;
    }
}