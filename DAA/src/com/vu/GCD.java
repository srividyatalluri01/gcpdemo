package com.vu;

public class GCD {

    public static void main(String[] args) {
    	GCD solution = new GCD();

        // Example array of integers
        int[] nums = {3,3};

        // Call the findGCD method and print the result
        int gcd = solution.findGCD(nums);
        System.out.println("GCD: " + gcd);
    }

    public int findGCD(int[] nums) {
        int largeNum = nums[0];
        int smallNum = nums[0];
        int rem;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > largeNum)
                largeNum = nums[i];

            if (smallNum > nums[i])
                smallNum = nums[i];
        }

        while (smallNum != 0) {
            rem = largeNum % smallNum;
            largeNum = smallNum;
            smallNum = rem;
        }
        return largeNum;
    }
}
