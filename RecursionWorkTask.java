package Mypackage;
 
import java.util.Scanner;
 
public class RecursionWork {
 
    static int sumRange(int start, int end) {
        if (start > end) {
            return 0;
        }
        return start + sumRange(start + 1, end);
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.print("Start: ");
        int start = sc.nextInt();
        System.out.print("End: ");
        int end = sc.nextInt();
 
        System.out.println("Sum of all the numbers between " + start + " and " + end + " is: " + sumRange(start, end));
    }
}
 