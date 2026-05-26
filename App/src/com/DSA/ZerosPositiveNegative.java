package com.DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ZerosPositiveNegative {

	public static void main(String[] args) {
		int arr[]= {0, -3, 5, -1, 0, 4, -2, 0, 7};
		List<Integer> zeros = new ArrayList<>();
		List<Integer> positives=new ArrayList<>();
		List<Integer> negatives = new ArrayList<>();
		
		for(int num : arr) {
			if(num<0) {
				negatives.add(num);
			}else if(num==0) {
				zeros.add(num);
			}else {
				positives.add(num);
			}
		}
		int index =0;
		for(int num : negatives) {
			arr[index]=num;
			index=index+1;
		}
		for(int num : zeros) {
			arr[index]=num;
			index=index+1;
		}
		for(int num : positives) {
			arr[index]=num;
			index=index+1;
		}
		System.out.println(Arrays.toString(arr));
		
		//Approach 2
		
		        int[] arr1 = {0, -3, 5, -1, 0, 4, -2, 0, 7};

		        int[] result = new int[arr.length];
		        int ind = 0;

		        // Step 1: Add negatives
		        for (int num : arr1) {
		            if (num < 0) {
		                result[ind++] = num;
		            }
		        }

		        // Step 2: Add zeros
		        for (int num : arr1) {
		            if (num == 0) {
		                result[ind++] = num;
		            }
		        }

		        // Step 3: Add positives
		        for (int num : arr1) {
		            if (num > 0) {
		                result[ind++] = num;
		            }
		        }

		        // Copy back to original array
		        System.arraycopy(result, 0, arr1, 0, arr1.length);

		        System.out.println("Rearranged Array: " + Arrays.toString(arr1));
		
		

	}

}
