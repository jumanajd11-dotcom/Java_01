import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        longest_word();

        numberOfOccurrences();

        largest_number();

        reverse();

        menu();

        randomNumbers();

        passwordStrength();

        fibonacci();
    }

    // 1.Write a program to find all of the longest word in a given dictionary.
    public static void longest_word() {
        String[] dictionary = {"cat", "dog", "red", "is", "am"};
        int maxlength = 0;
        for (int i = 0; i < dictionary.length; i++) {
            if (dictionary[i].length() > maxlength) {
                maxlength = dictionary[i].length();
            }
        }
        for (int i = 0; i < dictionary.length; i++) {
            if (dictionary[i].length() == maxlength) {
                System.out.println(dictionary[i]);
            }
        }
        System.out.println();
    }

    // 2. Write a program that displays the number of occurrences of an element in the array.
    public static void numberOfOccurrences() {
        int[] arrayNumber = {1, 1, 1, 3, 3, 5};
        String result = "";

        while (true) {
            System.out.println("Enter number or zero to exit: ");
            int number = input.nextInt();

            if (number == 0) {
                break;
            }
            int counter = 0;
            for (int i = 0; i < arrayNumber.length; i++) {
                if (arrayNumber[i] == number) {
                    counter++;
                }
            }
            result = result + number + " occurs " + counter + " times\n";
        }
        System.out.print(result);
        System.out.println();
    }

    // 3.Write a program to find the k largest elements in a given array. Elements in the array can be in any order.
    public static void largest_number() {

        int[] arrayLargest = {1, 4, 17, 7, 25, 3, 100};
        int k = 3;
        if (arrayLargest.length < k) {
            k = arrayLargest.length;
        }
        System.out.print(k + " largest elements of the said array are: ");
        Arrays.sort(arrayLargest);
        for (int i = arrayLargest.length - 1; i >= arrayLargest.length - k; i--) {
            System.out.print(arrayLargest[i] + " ");
        }
        System.out.println();
    }

    // 4. Create a method to reverse an array of integers. Implement the method without creating a new array.
    public static void reverse() {

        int[] originalArray = {5, 4, 3, 2, 1};
        originalArray = reverseArray(originalArray);

        System.out.print("Reversed Array: ");

        for (int i = 0; i < originalArray.length; i++) {
            System.out.print(originalArray[i] + "  ");
        }
        System.out.println();
    }

    public static int[] reverseArray(int[] array) {
        int right = array.length - 1;
        int left = 0;
        int temp = 0;
        while (left < right) {
            temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
        return array;
    }

    // 5. Write a menu driven Java program with following option:
    public static void menu() {
        System.out.println("Enter size of array: ");
        int size = input.nextInt();
        int[] arrayElement = new int[size];
        int choice;
        do {
            System.out.println("1- Accept, 2-Display, 3-Search, 4-Sort, 5-Exit ");
            System.out.println("Enter number choice");
            choice = input.nextInt();
            switch (choice) {
                case 1:
                    accept(arrayElement);
                    break;
                case 2:
                    display(arrayElement);
                    break;
                case 3:
                    search(arrayElement);
                    break;
                case 4:
                    sort(arrayElement);
                    break;
                case 5:
                    System.out.println("Exit");
                    break;
                default:
                    System.out.println("Invalid number");
            }
        }
        while (choice != 5);
    }

    public static void accept(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.println("Enter element: " + i + " ");
            array[i] = input.nextInt();
        }
    }

    public static void display(int[] array) {
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static void search(int[] array) {
        System.out.println("Enter the element to search: ");
        int key = input.nextInt();

        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                System.out.println(key + " found at index " + i);
                return;
            }
        }
        System.out.println(key + " not found");
    }

    public static void sort(int[] array) {
         for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        System.out.print("Sorted array: ");
        display(array);
    }

    //6. Create a method that generates a random number within a given range.
    // Allow the user to specify the range and call the method to display random numbers.
    public static void randomNumbers() {
        System.out.println("Enter the minimum value of the range: ");
        int min = input.nextInt();

        System.out.println("Enter the maximum value of the range: ");
        int max = input.nextInt();

        System.out.println("Enter the number of random numbers to generate: ");
        int count = input.nextInt();

        System.out.println("Random numbers within the specified range:");
        for (int i = 0; i < count; i++) {
            int number = generateRandom(min, max);
            System.out.print(number + " ");
        }
        System.out.println();
    }

    public static int generateRandom(int min, int max) {
        Random random = new Random();
        return random.nextInt(max - min + 1) + min;
    }

    // 7. Write a program that checks the strength of a password. Create a method that evaluates a
    //password based on criteria like length, inclusion of special characters, and uppercase/lowercase letters.
    public static void passwordStrength() {
        System.out.println("Enter a password: ");
        String password = input.next();

        int totalScore = checkLength(password) + checkSpecialCharacters(password) + checkUpperCaseLowerCase(password);

        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        } else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }
    }

    public static int checkLength(String password) {
        if (password.length() >= 8) {
            return 3;
        } else if (password.length() >= 6) {
            return 2;
        } else {
            return 0;
        }
    }

    public static int checkSpecialCharacters(String password) {
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                return 2;
            }
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            }
            if (Character.isLowerCase(c)) {
                hasLower = true;
            }
        }
        if (hasUpper && hasLower) {
            return 3;
        }
        return 0;
    }

    /*8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
         Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with 0 and 1,
         and each subsequent number in the sequence is the sum of the two preceding ones.*/
    public static void fibonacci() {
        System.out.println("Enter the number of Fibonacci terms to generate: ");
        int terms = input.nextInt();

        int a = 0;
        int b = 1;

        System.out.println("Fibonacci sequence with " + terms + " terms:");
        for (int i = 0; i < terms; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }

}








