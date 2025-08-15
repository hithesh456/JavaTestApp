public class ToUpperCase {
    public static void main(String[] args) {
        String str = toUpper("chintu");   // Call the function
        System.out.println(str);           // Prints: WELCOME
    }

    public static String toUpper(String s) {
        return s.toUpperCase();            // Uses built-in String method
    }
}