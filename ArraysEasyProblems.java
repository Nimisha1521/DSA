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

//Problem 2: Second Largest element 
    //Brute Force Approach 
    public static int SecondLargestElement1(int[] arr) {
        int n = arr.length;
        Arrays.sort(arr);
        int largest = arr[n-1];
        int secondLargest = -1;

        for(int i = n-2; i >=0; i--) {
            if (arr[i] != largest) {
                secondLargest = arr[i];
                break;
            }
        }
        return secondLargest;
    }
    
    //Better Approach  
    public static int SecondLargestElement2(int[] arr) {
        int largest = arr[0];
        for(int i = 1; i < arr.length; i++) {
            if ( arr[i] > largest) {
                largest = arr[i];
            }
        }
        int secondLargest = -1;
        for(int i = 0; i < arr.length; i++) {
            if (arr[i] > secondLargest && arr[i] < largest) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }
    
    //Optimal Approach   
    public static int SecondLargestElement3(int[] arr) {
        int largest = arr[0];
        int secondLargest = -1;

        for(int i = 1; i < arr.length ; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }

//Problem 3: Check if the array is sorted
    //Brute = better = optimal 
    public static boolean isSorted(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i+1]) {
                return false;
            }
        }
        return true;
    }
}
