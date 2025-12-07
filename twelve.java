
/**
 * Write a description of class twelve here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class twelve
{
    public static void main(String[]args){
        int[] arr = {5, 3, 5, 2, 5, 9, 1};
        
        int val = 5;
        int count = 0;
        for (int x = 0; x < arr.length; x++){
            if (arr[x] == val){
                count++;
            }
            if(count == 3){
                break;
            }
        }
        if(count >= 3){
            System.out.println(val+" appeared at least 3 times");
        }else{
            System.out.println(val+" did not appear at least 3 time");
        }
    }
}