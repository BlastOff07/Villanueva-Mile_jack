
/**
 * Write a description of class six here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class six
{
    public static void main(String[]args){
        int[] arr = {12, 45, 67, 22, 89};
        
        int sumOdd = 0;
        int oddCount = 0;
        for (int x : arr) {
            if (x % 2 != 0) {
                sumOdd += x;
                oddCount++;
            }
        }
        if (oddCount == 0){ System.out.println("No odd numbers.");
        }else{
            System.out.println("Average of odd numbers = " + (sumOdd / (double)oddCount));
        } 
    }
}