public class MoveAllZerosToEnd {
    public static void main(String[] args) {
        int[] array = {1, 0, 4, 3, 0, 0, 2, 0, 1, 0};
        // Print original array
        System.out.println("Original array:");
        for (int num : array) {
            System.out.print(num + " ");
        }
        // Create a new array to store result
        int[] result = new int[array.length];
        int index = 0;
        // Copy all non-zero elements to result
        for (int num : array) {
            if (num != 0) {
                result[index] = num;
                index++;
            }
        }
        // Zeros are already at the end by default (array default value is 0)
        // Print new array
        System.out.println("\nAfter moving all zeros to end:");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
