import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
 
//Problem 6: Rotate the array by one place 
    //Brute Force Approach
    public static void rotateArrayByOne1(int[] arr) {
        int n = arr.length;
        int[] temp = new int[n];
        temp[n-1] = arr[0];
        for(int i = 0; i < n-1; i++) {
            temp[i] = arr[i+1];
        }
        for(int num: temp) {
            System.out.println(num);
        }
    } 
  
    //Optimal Approach
    //see the extra space that is being used by me is o(1) but for this algorithm i have used O(n) space as i have used the array
    //Always clear the interviewer that what is the space used for this algo and what is the extra space used in this algo other than being provided
    public static void rotateArrayByOne2(int[] arr) {
        int n = arr.length;
         int first = arr[0];
        for(int i = 0; i < n-1; i++) {
            arr[i] = arr[i+1];
        }
       arr[n-1] = first;
        
    } 

//Problem 7:rotating the array by k places to the left 
    //Brute force 
    public static int[] rotateLeftByK1(int[] arr, int k) {
        int n = arr.length;
        k = k%n;
        int[] temp = new int[k];
        for(int i=0; i < k; i++) {
            temp[i] = arr[i];
        }
        for(int i=k; i < n; i++) {
            arr[i-k] = arr[i];
        }
        for(int i=n-k; i < n; i++) {
            arr[i] = temp[i - (n-k)];
        }
        return arr;
    }

    public static void leftRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        int[] temp = new int[n];
        int index = 0;
        for (int i = k; i < n; i++) {
        temp[index] = arr[i];
        index++;
        }

        for (int i = 0; i < k; i++) {
            temp[index] = arr[i];
            index++;
        }
        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        
        }
    }

    //optimal 
    public static int[] rotateLeftByK2(int[] arr, int k) {

    k = k % arr.length;

    reverse(arr, 0, k - 1);
    reverse(arr, k, arr.length - 1);
    reverse(arr, 0, arr.length - 1);

    return arr;
}

    public static void reverse(int[] arr, int start, int end) {
        while(start < end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;

        start++;
        end--;
    }
}

//Problem 8: rotating the array by k places th the right 
    //Brute force 
    public static int[] rotateRightByK1(int[] arr, int k) {
        int n = arr.length;
        k = k%n;
        int[] temp = new int[k];
        for(int i=n-k; i < n; i++) {
            temp[i - (n-k)] = arr[i];
        }
        for(int i=k; i < n; i++) {
            arr[i] = arr[i-k];
        }
        for(int i=0; i < k; i++) {
            arr[i] = temp[i];
        }
        return arr;
    }  
   
    public static void rightRotate(int[] arr, int k) {

        int n = arr.length;
        k = k % n;
        int[] temp = new int[n];
        int index = 0;
        for (int i = n - k; i < n; i++) {
            temp[index] = arr[i];
            index++;
        }
        for (int i = 0; i < n - k; i++) {
            temp[index] = arr[i];
            index++;
        }
        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }
    }
   
    //optimal 
    public static int[] rotateRightByK2(int[] arr, int k) {

    k = k % arr.length;
    
    reverse(arr, 0, arr.length - k - 1);
    reverse(arr, k - 1, arr.length - 1);
    reverse(arr, 0, arr.length - 1);

    return arr;
}

//Problem 9: Moving zeroes to the end 
    //Brute Force approach TC = O(n) SC = O(k) where k is the length of temp array 
    public static int[] moveZeroesToEnd1(int[] arr) {
        int[] temp = new int[arr.length];
        int j = 0;
        for(int i = 0; i < arr.length ; i++) {
            if (arr[i] != 0) {
                temp[j] = arr[i];
                j++;
            }
        }
        for(int i = 0; i < temp.length; i++) {
            arr[i] = temp[i];
        }
        for(int i = temp.length; i < arr.length; i++) {
            arr[i] = 0;
        }
        return arr;
    }
    //optimal approach TC = O(n) SC = O(1) no extra space used  
    public static int[] moveZeroesToEnd2(int[] arr) {
        int j = 0;
        for(int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        return arr;
    }

//Problem 10: Linear search 
    //Brute = better = optimal
    public static int linearSearch(int arr[], int target) {
        for(int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
               return i;
            }
        }
        return -1;
    }

 //Problem 11: Union of two sorted arrays 
    //Brute force 
    public static int[] unionSortedArrays1(int[] arr1, int[] arr2) {
        Set<Integer> set = new TreeSet<>();
        
        for(int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for(int i = 0; i < arr2.length; i++) {
            set.add(arr2[i]);
        }
        int[] union = new int[set.size()]; 
        int i = 0;
        for(int num: set) {
            union[i++] = num;
        }
    return union;
    }
    
    //optimal approach 
    //tc - O(n+m) sc - O(n + m)
    public static List<Integer> unionSortedArrays2(int[] arr1, int[] arr2) {
        List<Integer> union = new ArrayList<>();
        //yaha union naam ka array banana sahi nahi rahega kyuki usme insert krne ke liye apko indices bhi lagenege 
        int i = 0;
        int j = 0;
        while(i<arr1.length && j < arr2.length) {
            if(arr1[i] < arr2[j]) {
                if(union.size() == 0 || union.get(union.size() - 1) != arr1[i])
              union.add(arr1[i]);
               i++;
            } else if(arr1[i] ==  arr2[j]) {
                if(union.size() == 0 || union.get(union.size() - 1) != arr1[i])
              union.add(arr1[i]);
               i++;
               j++;
            } else {
                if(union.size() == 0 || union.get(union.size() - 1) != arr2[j])
                union.add(arr2[j]);
                j++;
            }
        }
        while (i < arr1.length) {
            if(union.size() == 0 || union.get(union.size() - 1) != arr1[i])
            union.add(arr1[i]);
            i++;
        }
        while (j < arr2.length) {
            if(union.size() == 0 || union.get(union.size() - 1) != arr2[j])
            union.add(arr2[j]);
            j++;
        }

        return union;
    }

//Problem 12: Union of two unsorted arrays 
    //Brute force 
    public static List<Integer>  unionUnsortedArrays1(int[] arr1, int[] arr2) {
        List<Integer> union = new ArrayList<>();
        for(int i = 0; i < arr1.length; i++) {
            if (!union.contains(arr1[i])) {
                union.add(arr1[i]);
            }
        }
        for(int j = 0; j < arr2.length; j++) {
            if (!union.contains(arr2[j])) {
                union.add(arr2[j]);
            }
        }
        return union;
    }

    //optimal 
    public static List<Integer> unionUnsortedArrays2(int[] arr1, int[] arr2) {
        Set<Integer> set = new HashSet<>();
        
        for(int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for(int i = 0; i < arr2.length; i++) {
            set.add(arr2[i]);
        }
        return new ArrayList<>(set);  //calls the arraylist constructor, it means create a new arraylist and copy the elements of set into it 
    }

//Problem 13: Intersection of two sorted arrays 
    //Brute 
    public static List<Integer> intersectionSortedArrays1(int[] arr1, int[] arr2) {
        List<Integer> intersection = new ArrayList<>();
        int[] visibility = new int[arr2.length];
        for(int i = 0; i < arr1.length; i++) {
            for(int j = 0; j < arr2.length; j++) {
                if (visibility[j] == 1) continue;
               if(arr1[i] == arr2[j] && visibility[j] == 0) {
                  intersection.add(arr2[j]);
                  visibility[j] = 1;
                  break;
               }
            }
        }
        return intersection;
    }

    //optimal 
    public static List<Integer> intersectionSortedArrays2(int[] arr1, int[] arr2) {
     List<Integer> intersection = new ArrayList<>();
        int i = 0;
        int j = 0;
        while(i < arr1.length && j < arr2.length) {
            if(arr1[i] == arr2[j]) {
                intersection.add(arr2[j]);
                i++;
                j++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                i++;
            }
        }
            return intersection;
    }

//Problem 14: Find missing number 
    //Brute 
    public static int findMissingNumber1(int[] arr) {
        for(int i = 0; i < arr.length + 1; i++) {
            int flag = 0;
            for(int j = 0; j < arr.length; j++) {
                if (i == arr[j]) {
                    flag =1;
                    break;
                }
            }
            if (flag == 0) {
                return i;
            }
        }
        return -1;
    }

    //better1 - using hashmap
    public static int findMissingNumber2(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < arr.length+1; i++) {
            map.put(i, 1);
        }
        for(int num : arr) {
            if (map.containsKey(num))  {
                map.remove(num);
            }  
        }
        return map.keySet().iterator().next();
    }

    //better2 - using hasharray prefer this for better instead of hashmap
    public static int findMissingNumber3(int[] arr) {
        int[] hash = new int[arr.length+1];
        
        for(int i = 0; i < arr.length; i++) {
            hash[arr[i]]++;
        }
        for(int i = 0; i < arr.length+1; i++) {
            if (hash[i] == 0)  {
               return i;
            }  
        }
        return -1;
    } 
    
    //optimal1 - using sum function 
    public static int findMissingNumber4(int[] arr) {
       int n = arr.length;
       int totalSum = (n * (n+1)) / 2;
       int expectedSum = 0; 
       for(int num: arr) {
        expectedSum += num;
       }
       int result = totalSum - expectedSum;
       return result;
    }

    //optimal2 - using XOR function 
    public static int findMissingNumber5(int[] arr) {
        int n = arr.length;
        int xor1 = 0;
        int xor2 = 0;
        for(int i = 0; i < n+1; i++) {
            xor1 = xor1 ^ i;
        }
        for (int num: arr) {
            xor2 = xor2 ^ num;
        }
        return xor1 ^ xor2;
    }

//Problem 15: Maximum consecutive ones 
    //brute = better = optimal 
    public static int maximumConsecutiveOnes(int[] arr) {
        int count = 0;
        int maxCount = 0;
        for (int num : arr) {
            if (num == 1) {
                count++;
                maxCount = Math.max(maxCount, count);
            } else {
                count = 0;
            }
        }
        return maxCount;
    }

//Problem 16: single number 
    //brute 
    public static int singleNumber1(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            int count = 0;
            for(int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            } 
            if (count == 1) {
                return arr[i];
            }
        }
        return 0;
    }

    //Better - using hasharray 
    public static int singleNumber2(int[] arr) {
        int max = arr[0];
        for(int num: arr) {
            max = Math.max(max, num);
        }
        int[] hash = new int[max + 1];
        for(int num: arr) {
            hash[num]++;
        }
        for(int num: arr) {
            if (hash[num] == 1) {
                return num;
            }
        }
        return -1;
    }

    //better - using hashmap better approachh for this questuion 
    public static int singleNumber3(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int num: arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(Integer key: map.keySet() ) {
            if (map.get(key) == 1) {
                return key;
            }
        }
        return -1;
        }

    //optimal 
    public static int singleNumber4(int[] arr) {
        int xor = 0;
        for (int num: arr) {
            xor ^= num;
        }
        return xor;
    }

//Problem 17:Longest Subarray with sum k
    //Brute 
    public static int longestSubarrayWithSumK1(int[] arr, int k) {
        int maxLen = 0;
        for(int i = 0; i < arr.length; i++) {
            int sum = 0;
            for(int j = i; j < arr.length; j++) {
                sum = sum + arr[j]; //here we were also adding another loop from i to j which would give the sum of exact subarray it was making the time complexity as o(n^3) but there was no need because we are doing the summation of the every possible element that could form the subarray from this line
                if (sum == k) {
                    maxLen = Math.max(maxLen, j-i+1);
                }
            }
           }
        return maxLen;
    }   

    //better 
    public static int longestSubarrayWithSumK2(int[] arr, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0; 
        int maxLen = 0;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sum == k) {
                maxLen = Math.max(maxLen, i+1);
            }
            if(map.containsKey(sum - k)) {
                maxLen = Math.max(maxLen, i - map.get(sum - k));
            }
            map.putIfAbsent(sum, i);
        }
        return maxLen;

    }

    //optimal
    public static int longestSubarrayWithSumK3(int[] arr, int k) {
        int left  = 0; 
        int right = 1;
        int maxLen =0;
        int sum = arr[0];
        while(right < arr.length) {
            
            while(left <= right && sum > k) {
                sum -= arr[left];
                left++;
            }
            if (sum == k) {
                maxLen = Math.max(maxLen, right - left +1);
            }
            right++;
            
        }
        return maxLen;
    }

}
