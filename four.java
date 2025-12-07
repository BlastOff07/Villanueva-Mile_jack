
/**
 * Write a description of class four here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class four
{
    public static void main(String[]args){
        int[] arr = {12, 45, 67, 22, 89};
        
        int min = arr[0];
        int max = arr[0];
        for (int x : arr) {
            if (x < min) min = x;
            if (x > max) max = x;
        }
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Min = " + min + " | Max = " + max);
                }
}