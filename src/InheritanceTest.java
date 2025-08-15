public class InheritanceTest {
    public static void main(String[] args) {
        SubExample sumsx = new SubExample();
        sumsx.hello();
        sumsx.display();
        BaseExample bx = new BaseExample();
        bx.hello();
        BaseExample bx1 = new SubExample();
        bx1.hello();
        // SubExample sx = new BaseExample();
        
    }
}
