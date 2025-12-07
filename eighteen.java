
/**
 * Write a description of class eighteen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class eighteen
{
    public static void main(String[]args){
        int[] numbers = {4, 7, 12, 7, 9, 15};

        boolean hasDuplicate = false;
        for (int x = 0; x < numbers.length; x++){
            for (int y = x + 1; y < numbers.length; y++){
                if (numbers[x] == numbers[y]){
                    hasDuplicate = true;
                    break;
                }
            }
            if (hasDuplicate){
                break;
            }
        }
        if (hasDuplicate){
            System.out.println("The array contains duplicate values.");
        }else{
            System.out.println("The array has no duplicates.");
        }
    }
}