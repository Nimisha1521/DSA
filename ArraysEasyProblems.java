import java.util.Arrays;

public class ArraysEasyProblems {
    

// Problem 1: Finding the Largest element in an array 
//Brute = Better
 public static int findingLargestElement1(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);
        int largestElement = arr[n-1];
        return largestElement;
    }

//Optimal Approach 
    public static int findingLargestElement2(int[] arr) {
        int n = arr.length;
        int largest = arr[0];
        for (int i = 0; i < n;i++) {
            if (largest < arr[i]) {
                largest = arr[i];
            }
        }
        return largest;

    }


}
