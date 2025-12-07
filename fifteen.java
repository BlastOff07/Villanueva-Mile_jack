
/**
 * Write a description of class fifteen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class fifteen
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        
        System.out.println("Enter 5 numbers: ");
        for (int x = 0; x < arr.length; x++) {
            System.out.print("Number " + (x+1) + ": ");
            arr[x] = sc.nextInt();
        }

        System.out.println("Numbers greater than 50:");
        for (int x = 0; x < arr.length; x++) {
            if (arr[x] > 50) {
                System.out.println(arr[x]);
            }
        }
    }
}