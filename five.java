
/**
 * Write a description of class five here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class five
{
    public static void main(String[]args){
        int[] arr = {13, 2, 9, 18, 27};
        
        int target = 22;
        boolean found = false;

        System.out.println("Searching for " + target + " in " + Arrays.toString(arr));

        for (int x = 0; x < arr.length; x++) {
            if (arr[x] == target) {
                System.out.println("Found at index " + x);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("Value not found.");
    }
}