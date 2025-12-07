
/**
 * Write a description of class eleven here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class eleven
{
    public static void main(String[]args){
        int[] arr = {13, 2, 9, 18, 27};
        
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("Even index elements:");
        for (int x = 0; x < arr.length; x += 2){
            System.out.println(arr[x]);
        }
    }
}