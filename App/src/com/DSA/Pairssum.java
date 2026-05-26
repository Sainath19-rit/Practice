package com.DSA;

import java.util.*;

public class Pairssum {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 5, 6, 1, 7};
        int target = 7;

        Arrays.sort(arr); // Sort array first
        int left = 0, right = arr.length - 1;

        System.out.println("Pairs with sum = " + target + ":");
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                System.out.println(arr[left] + " + " + arr[right] + " = " + target);
                left++;
                right--;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
    }
}
