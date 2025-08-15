public class LoopingEx {
    public static void main(String[] args) {
        for (int i=10; i>=0; i--) {
            if (i % 4 == 0) {
                System.out.println(i);
            }
        }
        int x = 0;
        while (x<10){
            System.out.println(x);
            x++;
        }
    }
}
