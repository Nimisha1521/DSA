import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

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

//Problem 4: Remove duplicates from the sorted array 
    //Brute force approach 
    public static int removeDuplicates1(int[] arr) {
        Set<Integer> set = new TreeSet<>();
        for (int num : arr) {
            set.add(num);
        }
        int i = 0;
        for (int num: set) {
            arr[i++] = num;
            System.out.println(arr[i]);
        }
        return i;
        
    }
    
    //Optimal
    public static int removeDuplicates2(int[] arr) {
        int i = 0;
        for(int j = 1; j < arr.length ;j++) {
           if(arr[i] != arr[j]) {
            i++;
            arr[i] = arr[j];
            
           }
        }
        return i+1;
    }

//Problem 5: Remove duplicates from the unsorted array
    //Brute force 
    public static void rempveDuplicatesUnsorted1(int[] arr) {
    int[] marked = new int[arr.length];
    int count = 0;
    for(int i = 0; i < arr.length; i++) {
        if (marked[i] == 1) continue;
        for(int j = i+1; j < arr.length; j++) {
            if (marked[j] == 0 && arr[i] == arr[j]) {
                marked[j] = 1;
                count++;
            }
            }
        }
    System.out.println(arr.length - count);

    }

    //Better
    public static void rempveDuplicatesUnsorted2(int[] arr) {
        int n = arr.length;
        for(int i = 0; i < n; i++) {
            for(int j = i+1; j < n; j++) {
                if (arr[i] == arr[j]) {
                    for(int k = j; k < n-1; k++) {
                        arr[k] = arr[k + 1];
                    }
                    n--;
                    j--;
                }
            }
        }
        System.out.println(n);
    }

    //better 2 
    public static int rempveDuplicatesUnsorted3(int[] arr) {
        Arrays.sort(arr);
        int i = 0;
        for(int j = 1; j < arr.length ;j++) {
           if(arr[i] != arr[j]) {
            i++;
            arr[i] = arr[j];
            
           }
        }
        return i+1;
    }
    
    //optimal - hashset
 
}
