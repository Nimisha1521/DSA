import java.text.CollationElementIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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

//Problem 2: Sort the array in non-decreasing order where array consist of only 0, 1, or 2.
    //Brute 
    //use merge sort 
    //TC - O(nlogn) SC - O(n)

    //Better 
    //TC - O(2N) SC - O(1)
    public static int[] sortColors2(int[] arr) {
        int count0 = 0;
        int count1 = 0;
        
        for(int num: arr) {
            if (num == 0) count0++; 
            else if ( num == 1) count1++; 
            
        }
        for(int i = 0; i < count0; i++) {
            arr[i] = 0;
        }
        for(int i = count0; i < count0 + count1; i++) {
            arr[i] = 1;
        }
        for(int i = count0 + count1; i < arr.length; i++) {
            arr[i] = 2;
        }
        return arr;
    }

    //optimal - Dutch National Flag Algorithm 
    //TC - O(N) SC - O(1)
    public static int[] sortColors3(int[] arr) {
        int low = 0; 
        int mid = 0;
        int high = arr.length-1;
        while (mid <= high) {
            if(arr[mid] == 0) {
                swap(arr, low, mid);
                low++;
                mid++;
            } else if(arr[mid] == 1) {
                mid++;
            } else {
                swap(arr, mid, high); 
                    high--;
                }
            }
            return arr;
    }
        
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    //kya bevkoofi hai if you are giving i and j then pass mid and low and if u are giving arr[i] and arr[j] them pass arr[mid] arr[high]

 //Problem 3:  Out of Integer array of size n, return the majority element of the array.
    //Brute 
    //TC - O(N^2) SC - O(1)
    public static int majorityElement(int[] arr) {
        int n = arr.length;
       
        for(int i = 0; i < arr.length; i++) {
            int count = 0;
            for(int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if(n/2 < count) {
                return arr[i];

            }
        }
        return -1;
    }

    //Better 
    //TC - O(N) + O(K) where k <= n so O(n) SC - O(n)
    public static int majorityElement2(int[] arr)  {
       Map<Integer, Integer> map = new HashMap<>();
       for(int num: arr) {
        map.put(num, map.getOrDefault(num, 0) + 1);
       }
     
       for(Map.Entry<Integer, Integer> entry: map.entrySet()) {
           if(entry.getValue() > arr.length / 2) {
            return entry.getKey(); 
           }
       }
       return -1;
    }

    //optimal - Moore's Voting algorithm
    //TC - O(N) SC - O(1)
    public static int majorityElement3(int[] arr) {
        int majority = 0;
        int count = 0;
        for(int num: arr) {
            if (count == 0) majority = num;
            if(majority == num) count++;
            else count--;
            
        }
        count = 0;
        for(int num: arr) {
            if (num == majority) count++;
        }
        
        return (count > arr.length/2) ? majority : -1;
    }

//Problem 4: Kadane algorithm 
    //Brute 
    //TC - O(N^3) SC - O(1)
    public static int kadaneAlgo1(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            for(int j = i; j < arr.length; j++) {
                int sum = 0;
                for(int k = i; k < j; k++) {
                    sum += k;
                }
                maxSum = Math.max(maxSum, sum);
            }
            
        }
        return maxSum;
    }

    //Better
    //TC - O(N^2) SC - O(1)
    public static int kadaneAlgo2(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length; i++) {
            int sum = 0;
            for(int j = i; j < arr.length; j++) {
                sum += arr[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }

    //optimal 
    //TC - O(N) SC - O(1)
    public static int kadaneAlgo3(int[] arr) {
        int maxSum = arr[0];
        int currSum = 0;
        for(int num: arr) {
            currSum+=num;
            maxSum = Math.max(maxSum, currSum);

            if(currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }

//Problem 5:  find the subarray with the largest sum and return the sum of the elements present in that subarray.
    //Brute 
    //TC - O(N^3) SC - O(1)
    public static void kadaneAlgo4(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int start = 0; 
        int end = 0;
        for(int i = 0; i < arr.length; i++) {
            for(int j = i; j < arr.length; j++) {
                int sum = 0;
                for(int k = i; k <= j; k++) {
                    sum += k;
                }
                if (maxSum < sum) {
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            //     maxSum = Math.max(maxSum, sum);
            //     start = i;
            //     end = j;
            // }
            
        }
        
    }
    for(int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    //Better 
    //TC - O(N^2) SC - O(1)
    public static void kadaneAlgo5(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int start = 0;
        int end = 0;
        for(int i = 0; i < arr.length; i++) {
            int sum = 0;
            for(int j = i; j < arr.length; j++) {
                sum += arr[j];
                if (maxSum < sum) {
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }
        for(int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    //optimal 
    //TC - O(N) SC - O(1)
    public static int kadaneAlgo6(int[] arr) {
        int maxSum = arr[0];
        int currSum = 0;
        int start = 0;
        int end = 0;
        for(int i = 0; i < arr.length; i++) {
            currSum+=arr[i];
            if (maxSum < currSum) {
                maxSum = currSum;
                end++;

            }

            if(currSum < 0) {
                currSum = 0;
                start = i;
            }
        }
        return maxSum;
    }

//Problem 6: Best time to buy and sell the stock
    ////Brute 
    /// TC - O(N^2) SC - O(1)
    public static int buySell1(int[] arr) {
        int maxProfit = 0;
        for(int i = 0; i < arr.length; i++) {
            for(int j = i+1; j < arr.length; j++) {
                int profit = arr[j] - arr[i];
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        return maxProfit;
    }

    //optimal 
    ////TC - O(N) SC - O(1)
    public static int buySell2(int[] arr) {
        int maxProfit = 0;
        int minPrice = arr[0];
        for(int price: arr) {
            int cost = price - minPrice;
            maxProfit = Math.max(maxProfit, cost);
            minPrice = Math.min(minPrice, price);
        }
        return maxProfit;
    }

/*Problem 7: Given an integer array nums of even length consisting of an equal number of positive and negative integers.Return the answer array in such a way that the given conditions are met:
Every consecutive pair of integers have opposite signs.
For all integers with the same sign, the order in which they were present in nums is preserved.
The rearranged array begins with a positive integer.*/
    //1st variety - the no of positives and negatives are equal 
    //Brute
    // TC - O(2N) SC - O(N)
    public static int[] rearrange1(int[] arr) {
        int[] positiveArr = new int[arr.length/2];
        int[] negativeArr = new int[arr.length/2];
        int pos = 0;
        int neg = 0;
        for(int num: arr) {
            if(num > 0) {
               positiveArr[pos++] = num;
            } else {
                negativeArr[neg++] = num;
            }
        }
        pos = 0;
        neg = 0;
        for(int i = 0; i < arr.length; i++) {
            if(i % 2 == 0) {
                arr[i] = positiveArr[pos++];
            } else {
                arr[i] = negativeArr[neg++];
            }
        }
        return arr;
    }

    //optimal // TC - O(2N) SC - O(N)
    public static int[] rearrange2(int[] arr) {
        int[] result = new int[arr.length];
        int pos = 0;
        int neg = 1;
        for(int num: arr) {
            if(num > 0) {
               result[pos] = num;
               pos = pos + 2;
            } else {
                result[neg] = num;
                neg = neg + 2;
            }
        }
        return result;
    }

//Problem 8: 2nd variety -  where no of positives and negatives are not equal 
    // TC - O(N) SC - O(2N)
    public static int[] rearrange3(int[] arr) {
        List<Integer> positive = new ArrayList<>();
        List<Integer> negative = new ArrayList<>();
        int pos = 0;
        int neg = 0;
        for(int num: arr) {
            if(num > 0) {
              positive.add(num);
            } else {
              negative.add(num);
            }
        }
        pos = 0;
        neg = 0; 
        int i = 0;
        while(pos < positive.size() && neg < negative.size()) {
            arr[i++] = positive.get(pos++);
            arr[i++] = negative.get(neg++);
        }
        while(pos < positive.size()) {
            arr[i++] = positive.get(pos++);
        }
        while(neg < negative.size()) {
            arr[i++] = negative.get(neg++);
        }
        
        return arr;
    }
    
//Problem 9: Given an integer array nums, return a list of all the leaders in the array.
    //Brute Force
    //TC - O(N^2) SC - O(1) and SC -  O(N) including the output list
    public static List<Integer> leadersOfArray1(int[] arr) {
        List<Integer> result = new ArrayList<>();
        
        for(int i = 0; i < arr.length; i++) {
            boolean flag = true;
            for(int j = i+1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    flag = false;
                    break;
                }
            }
            
            if (flag) {
                result.add(arr[i]);
            }
        }
        
        return result;
    }
    
    //optimal 
    //TC - O(N) SC - O(1) and SC -  O(N) including the output list 
    public static List<Integer> leadersOfArray2(int[] arr) {
        List<Integer> result = new ArrayList<>();
        int max = arr[arr.length - 1];
        result.add(max);
        
        for(int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] >= max) {
                max = arr[i];
                result.add(arr[i]);
            }
        }
        Collections.reverse(result);
        return result;
    }

//Problem 10: Longest Consecutive sequence in an array 
    //Brute 
    //TC - O(N^3) SC - O(1)
    public static boolean linearSearchArr(int[] arr, int target) {
        for(int num: arr) {
            if(num == target) {
                return true;
            }
        }
        return false;
    }
    public static int longestConsecutiveSequence1(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        int max = 1;
        for(int i = 0; i < arr.length; i++) {
            int count = 1;
           while(linearSearch(arr, arr[i] + 1)) {
            count++;
            arr[i]++;
           }
           max = Math.max(max, count);
            }
            return max;
        }

    //better
    //TC - O(NlogN) SC - O(1)
    public static int longestConsecutiveSequence2(int[] arr) {
        if (arr.length == 0) return 0;

        Arrays.sort(arr);
        int max = 1;
        int count = 1;
        int beforeElement = arr[0];
        
        for(int num: arr) {
            if (num == beforeElement) continue;
            if(num - 1 == beforeElement) {
                count++;   
            } else {
                max = Math.max(max, count);
                count = 1;
            }
            beforeElement = num;
        }
        max = Math.max(max, count);

        return max;
    }

    //optimal
    //TC - O(N) SC - O(N)
    
    public static int longestConsecutiveSequence3(int[] arr) {
        if (arr.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for(int num: arr) {
            set.add(num);
        }
        int max = 1; 
       
        for(int num: set) {
            int count = 1;
            if(!set.contains(num-1)) {
               while (set.contains(num + 1)) {
                count++;
                num++;
               }
               max = Math.max(max, count);
              
            }
        }
        
        return max;
    }
    
//Problem 11: Given an m x n integer matrix, if an element is 0, set its entire row and column to 0. You must do it in place.
    //brute
    //TC - O(N*M)*O(N+M)    SC - O(1) 
    public static void markRow(int[][] arr, int row) {
        int m = arr[0].length;
        for(int j = 0; j < m; j++) {
            if(arr[row][j] != 0)
            arr[row][j] = -1;
        }
    }
    public static void markColumn(int[][] arr, int column) {
        int n = arr.length;
        for(int i = 0; i < n; i++) {
            if(arr[i][column] != 0)
            arr[i][column] = -1;
        }
    }
    public static void setZeroes1(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if (arr[i][j] == 0) {
                    markRow(arr, i);
                    markColumn(arr, j);
                }
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if (arr[i][j] == -1) {
                    arr[i][j] = 0;
                }
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.println(arr[i][j] + " ");
            }

            }

    }

    //better 
    //TC - O(N*M)    SC - O(N+M) 
    public static void setZeroes2(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int[] row = new int[n];
       
        int[] col = new int[m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if (arr[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
    }
    for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if (row[i] == 1 || col[j] == 1) {
                    arr[i][j] = 0;
                }
            }
    }

}
    
    //optimal
    //TC - O(N*M)    SC - O(1)
    public static void setZeroes3(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int col0 = 1; 
        for(int i = 0;i < arr.length; i++) {
            if(arr[i][0] == 0) {
                col0 = 0;
            }
            for(int j = 1; j < arr[0].length; j++) {
                if(arr[i][j] == 0) {
                    arr[i][0] = 0;
                    arr[0][j] = 0;
                }
            }
        }
        for(int i = n-1; i >= 0; i--) {
            for(int j = m - 1; j > 0; j--) {
                if (arr[i][0] == 0 || arr[0][j] == 0) {
                    arr[i][j] = 0;
                }
            }
        }
        for(int i = 0; i < arr.length; i++) {
            if (col0 == 0) {
               arr[i][0] = 0;
            }
        }
    }

//Problem 12: Given an N * N 2D integer matrix, rotate the matrix by 90 degrees clockwise.The rotation must be done in place, meaning the input 2D matrix must be modified directly.
    //Brute 
    //TC - O(N*N)    SC - O(N*N)
    public static int[][] rotate90I(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        int[][] result = new int[n][m];
        
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                result[j][n-i-1] = arr[i][j];
            }
        }
        return result;
    }

    //Optimal 
    //TC = O(N*N)    SC - O(1)sz
    public static int[][] rotate90II(int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;
        
        for(int i = 0; i < n-1; i++) {
            for(int j = i+1; j < m; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m/2; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[i][m-j-1];
                arr[i][m-j-1] = temp;
            }
        
        return arr;
    }
}

