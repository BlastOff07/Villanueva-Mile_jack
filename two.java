
/**
 * Write a description of class two here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class two
{
    public static void main(String[]args){
        int[] arr = {7, 12, 7, 5, 7, 1, 4, 5, 6, 2};
        int count = 0;
        for (int x : arr){
            if (x == 7) 
            count++;
        }

        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Number 7 appears: " + count);
    }
}