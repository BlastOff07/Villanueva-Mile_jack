
/**
 * Write a description of class sixteen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class sixteen
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num < 0) {
            num = Math.abs(num);
        }
        if (num == 0) {
            System.out.println("The number has 1 digit.");
            return;
        }

        int count = 0;
        for (int x = num; x > 0; x /= 10) {
            count++;
        }
        System.out.println("The number has " + count + " digits.");
    }
}