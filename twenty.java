
/**
 * Write a description of class twenty here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class twenty
{
    public static void main(String[] args) {
        int[] numbers = {10, 22, 35, 40, 17, 28, 19, 50};

        System.out.println("numbers greater than 20:");
        for (int x = 0; x < numbers.length; x++) {
            if (numbers[x] % 2 == 0 && numbers[x] > 20){
                System.out.println(numbers[x]);
            }
        }
    }
}