package dsa_chapter1_creativity;

import java.util.Scanner;

public class FindSecondLargest {
    private int first;
    private int second;

    public static int[] swapValues(int first, int second) {
        //using bitwise XOR a ^ a == 0 and a ^ 0 == a preserves 32 bits without overflow
        first = first ^ second;
        second = first ^ second;
        first = first ^ second;
        return new int[]{first, second};
    }



    public static Integer secondLargest(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null;
        }

        Long largest = null;
        Long secondLargest = null;

        for (int x : nums) {
            long val = x;
            if (largest == null || val > largest) {
                secondLargest = largest;
                largest = val;
            } else if ( val != largest && (secondLargest == null || val > secondLargest)){
                secondLargest = val;
            }

        }
        return secondLargest == null ? null : secondLargest.intValue();
    }

    public static void main(String[] args) {
        int[] values = new int[] {1,2,3,4,5,6,7,8,9,10};
        int value = secondLargest(values);

        System.out.println("test" + value);

        System.out.println("testing user values:");

        int firstValue = values[0];
        int secondValue = values[1];

        System.out.println("values[0] = " + firstValue + "\n" +
                "values[1] = " + secondValue);
        int[] swapValues2 = swapValues(firstValue, secondValue);
        System.out.println("values after swap\n" + "values[0] = " + swapValues2[0] + "\n" +
                "values[1] = " + swapValues2[1]);


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first integer: ");
        int firstInput = sc.nextInt();

        System.out.print("Enter second integer: ");
        int secondInput = sc.nextInt();

        int[] swapped = swapValues(firstInput, secondInput);
        System.out.println("Before swap: first = " + firstInput + ", second = " + secondInput);
        System.out.println("After swap:  first = " + swapped[0] + ", second = " + swapped[1]);







    }
}
