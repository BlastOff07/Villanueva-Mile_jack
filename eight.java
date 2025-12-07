
/**
 * Write a description of class eight here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class eight
{
    public static void main(String[]args){
        int[] original = {7, 12, 7, 5, 7};
        int[] copy = new int[original.length];
        
        for(int x = 0; x < original.length; x++){
            copy[x] = original[x];
        }
        for(int num : copy){
            System.out.print(num+" ");
        }
    }
}