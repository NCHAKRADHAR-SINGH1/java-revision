import java.util.Scanner;

class ArraysRev1 {

    static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    static int arraySum(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }

    static double averageOfArray(int[] array) {
        int sum = arraySum(array);
        return (double) sum / array.length;
    }

    static int maxOfArray(int[] array) {
        int max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }

        return max;
    }

    static int minOfArray(int[] array) {
        int min = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }

        return min;
    }

    // Linear Search (works for both sorted and unsorted arrays)
    static int searchElement(int[] array, int element) {

        for (int i = 0; i < array.length; i++) {

            if (array[i] == element) {
                return i;
            }
        }

        return -1;
    }

    static void countEvenOdd(int[] array) {

        int evenCount = 0;
        int oddCount = 0;

        for (int num : array) {

            if (num % 2 == 0)
                evenCount++;
            else
                oddCount++;
        }

        System.out.println("Even Count : " + evenCount);
        System.out.println("Odd Count  : " + oddCount);
    }

    static void reverseArray(int[] array) {

        int left = 0;
        int right = array.length - 1;

        while (left < right) {

            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }

        System.out.println("Reversed Array:");
        printArray(array);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean arrayOperations = true;

        while (arrayOperations) {

            System.out.println("\n========== ARRAY UTILITY ==========");
            System.out.println("1. Display Array");
            System.out.println("2. Find Sum");
            System.out.println("3. Find Average");
            System.out.println("4. Find Maximum");
            System.out.println("5. Find Minimum");
            System.out.println("6. Search an Element");
            System.out.println("7. Count Even and Odd Numbers");
            System.out.println("8. Reverse Array");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Array Elements:");
                    printArray(arr);
                    break;

                case 2:
                    System.out.println("Sum = " + arraySum(arr));
                    break;

                case 3:
                    System.out.println("Average = " + averageOfArray(arr));
                    break;

                case 4:
                    System.out.println("Maximum = " + maxOfArray(arr));
                    break;

                case 5:
                    System.out.println("Minimum = " + minOfArray(arr));
                    break;

                case 6:
                    System.out.print("Enter element to search: ");
                    int index = searchElement(arr, sc.nextInt());

                    if (index == -1)
                        System.out.println("Element Not Found.");
                    else
                        System.out.println("Element Found at Index : " + index);

                    break;

                case 7:
                    countEvenOdd(arr);
                    break;

                case 8:
                    reverseArray(arr);
                    break;

                case 9:
                    arrayOperations = false;
                    System.out.println("Thank you for using Array Utility!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}
