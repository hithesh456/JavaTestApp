public class arraysEx {
    public static void main(String[] args) {
        // Declare and initialize an integer array
        //int[] myArray = {1, 10, 13, 19, 51};
        //String[] myArray = {"hithesh", "praveen", "parmesh"};
        // Print the array elements using a traditional for loop
        boolean[] myArray = {true,false,true,true};
        for (int i = 0; i < myArray.length; i++) {
            System.out.println("Element at index " + i + ": " + myArray[i]);
        }
    }
}