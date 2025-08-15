public class CalculatorService {
    public int add(int x, int y) {
        int sum = x+y;
        return sum;
    }
    public int add(int x, int y, int z) {
        int sum = x+y+z;
        return sum;
    }
    public int add(int arr[]) {
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum = sum+arr[i];
        }
        return sum;
    }
    public int substract(int x, int y) {
        int sub = x-y;
        return sub;
    }
    public int multiplication(int x, int y) {
        int multiply = x*y;
        return multiply;
    }

}
