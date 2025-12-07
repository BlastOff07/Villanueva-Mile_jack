
/**
 * Write a description of class one here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class one
{
    public static void main(String[]args){
        Scanner x = new Scanner(System.in);
        int num;
        do{
            System.out.println("Enter number From 1 to 100");
            num = x.nextInt();
        }while(num<1||num>100);
        System.out.print("You Entered Number: "+num);
    }
}