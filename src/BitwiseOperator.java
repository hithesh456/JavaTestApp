public class BitwiseOperator {
    public static void main(String[] args) {
        int a = 5;
        int b = 3;
// Bitwise operator actually works with Binary - Hint8
        System.out.println("a & b (AND): " + (a & b));
        System.out.println("a | b (OR): " + (a | b));
        System.out.println("a ^ b (XOR): " + (a ^ b));
        System.out.println("~a (NOT): " + (~a));

        System.out.println("a << 1 (Left shift): " + (a << 1));
        System.out.println("a >> 1 (Right shift): " + (a >> 1));
    }
}
