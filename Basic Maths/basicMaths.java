import java.lang.Math;
public class basicMaths {
    
    //1.Count all the digits of the number 
    public static int countDigits(int num) {
        int count = 0;
        while(num != 0) {
            num = num/10;
            count++;
        }
        return count;
    }
 
    //2.Count number of odd digits in a number 
    public static int countOdd(int num) {
        int count = 0;
        while(num != 0) {
            int n = num % 10;
            num = num/10;
            
            if (n % 2 != 0) {
                count++;
            }
        }
        return count;
    }

    //3.Reverse the number 
    public static int reverse(int num) {
        int reverseNum = 0;
        while(num != 0) {
            int n = num%10;
            reverseNum = reverseNum*10 + n;
            num = num/10;
        }
        return reverseNum;
    }

    //4.Palindrome Number 
    public static boolean palindrome(int num) {
        int originalNum = num;
        int reverseNum = 0;
        while(num != 0) {
            int n = num%10;
            reverseNum = reverseNum*10 + n;
            num = num/10;
        }
        if (reverseNum == originalNum) {
            return true;
        }
        return false;
    }

    //5.Return the largest digit in a number
    public static int largestDigit(int num) {
        int largest = 0;
        while(num != 0) {
            int n = num%10;
            if (largest < n) {
                largest = n;
            }
            num = num/10;
        }
        return largest;
    }

    //6.Factorial of a given number
    public static int fact(int num) {
        int factorial = 1;
        if (num == 0 || num == 1) {
            return 1;
        }
        for(int i = 1; i <= num; i++) {
            factorial = factorial * i;
        }
        return factorial;

    }

    //7.Check if a number is armstrong
    public static boolean armstrong(int num) {
        int originalNum = num;
        int armNum = 0;
        while(num != 0) {
            int n = num%10;
            armNum += Math.pow(n, 3);
            num = num/10;
        }
        if (armNum == originalNum) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(armstrong((370)));
    }
}
