
/**
 * Write a description of class ten here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class ten
{
    public static void main(String[]args){
        int[] arr = {13, 2, 9, 18, 27};
        
        int index = -1;
        for (int x = 0; x < arr.length; x++) {
            if (arr[x] % 2 == 0) {
                index = x;
                break;
            }
        }
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("First even index = " + index);
    }
}