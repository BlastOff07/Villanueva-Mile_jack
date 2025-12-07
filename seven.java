
/**
 * Write a description of class seven here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class seven
{
    public static void main(String[]args){
        int[] arr = {10, -5, 22, -8, 17};
        
        int[] positive = Arrays.copyOf(arr, arr.length);
        for (int x = 0; x < positive.length; x++) {
            if (positive[x] < 0){
                positive[x] = -positive[x];
            }
        }
        System.out.println("Original: " + Arrays.toString(arr));
        System.out.println("Converted: " + Arrays.toString(positive));
    }
}