public class GreetTest {
    public static void main(String[] args) {
        String name = "pravalika";
        boolean isMale = false;
        GreetEx x;
        if (isMale){
            x=new MaleEx();
        }
        else {
            x= new FemaleEx();
        }
        x.greet(name);
    }
}
