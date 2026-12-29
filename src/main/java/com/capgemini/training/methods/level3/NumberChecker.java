package com.capgemini.training.methods.level3;

import java.util.Arrays;

/**
 * Utility class with static methods for number properties, digit analysis, and factor checks.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class NumberChecker {
    public static int countDigits(int number) {
        int temp = Math.abs(number);
        if (temp == 0) return 1;
        int count = 0;
        while (temp > 0) {
            count++;
            temp /= 10;
        }
        return count;
    }

    public static int[] getDigits(int number) {
        int count = countDigits(number);
        int[] digits = new int[count];
        int temp = Math.abs(number);
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = temp % 10;
            temp /= 10;
        }
        return digits;
    }

    public static boolean isDuckNumber(int[] digits) {
        for (int d : digits) {
            if (d != 0) return true;
        }
        return false;
    }

    public static boolean isArmstrong(int number, int[] digits) {
        int power = digits.length;
        double sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, power);
        }
        return (int) sum == number;
    }

    public static int[] findLargestAndSecondLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int d : digits) {
            if (d > largest) {
                secondLargest = largest;
                largest = d;
            } else if (d > secondLargest && d != largest) {
                secondLargest = d;
            }
        }
        return new int[]{largest, secondLargest};
    }

    public static int[] findSmallestAndSecondSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int d : digits) {
            if (d < smallest) {
                secondSmallest = smallest;
                smallest = d;
            } else if (d < secondSmallest && d != smallest) {
                secondSmallest = d;
            }
        }
        return new int[]{smallest, secondSmallest};
    }

    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for (int d : digits) sum += d;
        return sum;
    }

    public static double sumOfSquaresOfDigits(int[] digits) {
        double sum = 0;
        for (int d : digits) sum += Math.pow(d, 2);
        return sum;
    }

    public static boolean isHarshad(int number, int[] digits) {
        int sum = sumOfDigits(digits);
        return sum != 0 && number % sum == 0;
    }

    public static int[][] digitFrequency(int[] digits) {
        int[] counts = new int[10];
        for (int d : digits) counts[d]++;
        int unique = 0;
        for (int c : counts) if (c > 0) unique++;
        int[][] freq = new int[unique][2];
        int idx = 0;
        for (int d = 0; d < 10; d++) {
            if (counts[d] > 0) {
                freq[idx][0] = d;
                freq[idx][1] = counts[d];
                idx++;
            }
        }
        return freq;
    }

    public static int[] reverseArray(int[] arr) {
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        return rev;
    }

    public static boolean areArraysEqual(int[] a, int[] b) {
        return Arrays.equals(a, b);
    }

    public static boolean isPalindrome(int[] digits) {
        return areArraysEqual(digits, reverseArray(digits));
    }

    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public static boolean isNeon(int number) {
        int sq = number * number;
        return sumOfDigits(getDigits(sq)) == number;
    }

    public static boolean isSpy(int number) {
        int[] digits = getDigits(number);
        int sum = 0, prod = 1;
        for (int d : digits) {
            sum += d;
            prod *= d;
        }
        return sum == prod;
    }

    public static boolean isAutomorphic(int number) {
        String nStr = String.valueOf(number);
        String sqStr = String.valueOf((long) number * number);
        return sqStr.endsWith(nStr);
    }

    public static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }

    public static int[] getFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) if (number % i == 0) count++;
        int[] factors = new int[count];
        int idx = 0;
        for (int i = 1; i <= number; i++) if (number % i == 0) factors[idx++] = i;
        return factors;
    }

    public static int getGreatestFactor(int[] factors) {
        int max = factors[0];
        for (int f : factors) if (f > max) max = f;
        return max;
    }

    public static int sumFactors(int[] factors) {
        int sum = 0;
        for (int f : factors) sum += f;
        return sum;
    }

    public static long productFactors(int[] factors) {
        long prod = 1;
        for (int f : factors) prod *= f;
        return prod;
    }

    public static double productOfCubes(int[] factors) {
        double prod = 1;
        for (int f : factors) prod *= Math.pow(f, 3);
        return prod;
    }

    private static int sumProperDivisors(int number) {
        int sum = 0;
        for (int i = 1; i < number; i++) if (number % i == 0) sum += i;
        return sum;
    }

    public static boolean isPerfect(int number) {
        return number > 0 && sumProperDivisors(number) == number;
    }

    public static boolean isAbundant(int number) {
        return sumProperDivisors(number) > number;
    }

    public static boolean isDeficient(int number) {
        return sumProperDivisors(number) < number;
    }

    private static int factorial(int n) {
        int f = 1;
        for (int i = 2; i <= n; i++) f *= i;
        return f;
    }

    public static boolean isStrong(int number) {
        int sum = 0;
        for (int d : getDigits(number)) sum += factorial(d);
        return sum == number;
    }

    public static void main(String[] args) {
        int num = 153;
        int[] digits = getDigits(num);
        System.out.println("Number: " + num + ", Digits: " + Arrays.toString(digits));
        System.out.println("Armstrong: " + isArmstrong(num, digits));
        System.out.println("Harshad: " + isHarshad(num, digits));
        System.out.println("Palindrome: " + isPalindrome(digits));
        System.out.println("Prime: " + isPrime(num) + ", Buzz: " + isBuzz(num));
        System.out.println("Perfect(6): " + isPerfect(6) + ", Strong(145): " + isStrong(145));
    }
}
