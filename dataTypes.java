public class dataTypes {
    public static void main(String[] args) {
        // Primitive Data Types
        int myNum = 5;               // Integer (whole number)
        float myFloatNum = 5.99f;    // Floating point number
        char myLetter = 'D';         // Character
        boolean myBool = true;       // Boolean
        String myText = "Hello";     // String (not a primitive data type, but commonly used)

        // Non-Primitive Data Types
        int[] myNumbers = {10, 20, 30}; // Array
        java.util.ArrayList<String> myList = new java.util.ArrayList<>(); // ArrayList
        myList.add("Apple");
        myList.add("Banana");

        // Displaying the values
        System.out.println("Integer: " + myNum);
        System.out.println("Float: " + myFloatNum);
        System.out.println("Character: " + myLetter);
        System.out.println("Boolean: " + myBool);
        System.out.println("String: " + myText);
        System.out.println("Array: " + java.util.Arrays.toString(myNumbers));
        System.out.println("ArrayList: " + myList);
    }
}
