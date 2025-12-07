
/**
 * Write a description of class seventeen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class seventeen
{
    public static void main(String[]args){
        int[] numbers = {10, 45, 32, 67, 29};

        int highest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;
        for (int x = 0; x < numbers.length; x++) {
            int current = numbers[x];
            if (current > highest) {
                secondHighest = highest;
                highest = current;
            } else if (current > secondHighest && current != highest) {
                secondHighest = current;
            }
        }

        System.out.println("The second highest number is: " + secondHighest);
    }
}