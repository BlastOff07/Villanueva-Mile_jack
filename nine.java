
/**
 * Write a description of class nine here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class nine
{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        
        int sum = 0, input;
        do {
            System.out.print("Enter number (0 to stop): ");
            input = sc.nextInt();
            sum += input;
        } while (input != 0);
        System.out.println("Total sum = " + sum);
    }
}