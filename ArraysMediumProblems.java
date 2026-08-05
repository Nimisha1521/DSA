import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ArraysMediumProblems {
//Problem 1: Two sum 
    //Brute force 
    //TC - O(N^2) SC - O(1)
    public static int[] twoSum1(int[] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            for(int j = i; j < arr.length; j++)  {
                if(arr[i] + arr[j] == target) {
                   return new int[] {i,j};
                }
            }
        }
        return new int[] {};
    }

    //optimal solution for unsorted array 
    //TC - O(N) SC - O(N)
    public static int[] twoSum2(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < arr.length; i++) {
            int result = target - arr[i];
            if(map.containsKey(result)) {
                return new int[] {i, map.get(result)};
            }
            map.put(arr[i], i);
        }
        return new int[] {};
    }

    //optimal solution for sorted array 
    //TC - O(NlogN) + O(N) = O(NlogN) SC - O(1)
    public static int[] twoSum3(int[] arr, int target) {
        Arrays.sort(arr);
        int left = 0; 
        int sum = 0;
        int right = arr.length - 1;
        while (left < right) {
            sum = arr[left] + arr[right];
            if (sum == target) {
                return new int[] {left, right};
            } else if (sum > target) {
                right--;
            } else {
                left++;
            }
        }
        return new int[] {};

    }

}
