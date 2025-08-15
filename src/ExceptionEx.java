public class ExceptionEx {
    public static void main(String[] args) {
        int x = 10;
        int y = 0;
        try {
            int z = div(x,y);
            System.out.println(z);
        }
        catch (ArithmeticException e){
            System.out.println("invalid y value"+ e.getMessage());
        }
        catch (Exception e){
            System.out.println("invalid y value, please give a valid value"+ e.getMessage());
            e.printStackTrace();
        }
        finally {
            System.out.println("close all the resources");
        }
    }
    public static int div(int x, int y) throws IllegalArgumentException{
        if (y==0){
            IllegalArgumentException ie = new IllegalArgumentException("Y value should not be Zero");
            throw ie;
        }
        int z = x/y;
        System.out.println(z);
        return z;
    }
}