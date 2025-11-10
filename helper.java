import java.util.Stack;

/**
 * Kelas helper yang menyediakan fungsionalitas untuk mengevaluasi
 * ekspresi matematika string.
 */
public class helper {

    /**
     * Mengevaluasi ekspresi matematika dalam notasi infix.
     * Metode ini menggunakan algoritma Shunting Yard untuk mengonversi
     * dan mengevaluasi ekspresi menggunakan dua stack (operands dan operators).
     *
     * @param input String ekspresi matematika yang akan dievaluasi (misal: "10 + 2 * 5").
     * @return Hasil perhitungan ekspresi sebagai double.
     */
    public static double evaluate(String input) {
        double result = 0;
        char[] inputArr = input.toCharArray();
        Stack<Double> operands = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < inputArr.length; i++) {
            if (inputArr[i] == ' ') {
                continue;
            }
            if (inputArr[i] >= '0' && inputArr[i] <= '9') {
                StringBuilder sb = new StringBuilder();
                while (i < inputArr.length && (inputArr[i] >= '0' && inputArr[i] <= '9' || inputArr[i] == '.')) {
                    sb.append(inputArr[i++]);
                }
                operands.push(Double.parseDouble(sb.toString()));
                i--;
            } else if (inputArr[i] == '(') {
                operators.push(inputArr[i]);
            } else if (inputArr[i] == ')') {
                while (operators.peek() != '(') {
                    operands.push(applyOp(operators.pop(), operands.pop(), operands.pop()));
                }
                operators.pop();
            } else if (inputArr[i] == '+' || inputArr[i] == '-' || inputArr[i] == '*' || inputArr[i] == '/') {
                while (!operators.empty() && hasPrecedence(inputArr[i], operators.peek())) {
                    operands.push(applyOp(operators.pop(), operands.pop(), operands.pop()));
                }
                operators.push(inputArr[i]);
            }
        }
        while (!operators.empty()) {
            operands.push(applyOp(operators.pop(), operands.pop(), operands.pop()));
        }
        result = operands.pop();
        return result;
    }

    /**
     * Memeriksa presedensi (urutan prioritas) antara dua operator.
     *
     * @param op1 Operator pertama (operator saat ini).
     * @param op2 Operator kedua (operator di puncak stack).
     * @return true jika op2 memiliki presedensi lebih tinggi atau sama dengan op1,
     * false jika sebaliknya.
     */
    private static boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')') {
            return false;
        }
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * Menerapkan operasi matematika ke dua operand.
     *
     * @param op Operator yang akan diterapkan (+, -, *, /).
     * @param b  Operand kedua (angka di sisi kanan).
     * @param a  Operand pertama (angka di sisi kiri).
     * @return Hasil dari (a op b).
     * @throws UnsupportedOperationException jika terjadi pembagian dengan nol.
     */
    private static double applyOp(char op, double b, double a) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0) {
                    throw new UnsupportedOperationException("Cannot divide by zero");
                }
                return a / b;
        }
        return 0;
    }
}