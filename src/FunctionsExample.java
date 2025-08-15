public class FunctionsExample {
    public static void main(String[] args) {
        int result = add(5,6);
        System.out.println(result);
        int result1 = add(7,9);
        System.out.println(result1);
        boolean result2 = isEven(5);
        System.out.println(result2);
        String result3 = cancate("Hithesh", "jalaparthi");
        System.out.println(result3);
    }
    public static int add(int x, int y) {
        int sum = x+y;
        return sum;
    }
    public static boolean isEven(int x) {
        boolean b = x%2 == 0;
        return b;
    }
    public static String cancate(String x, String y) {
        String b = x + y;
        return b;
    }
}
