
/**
 * Write a description of class thirteen here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class thirteen
{
    public static void main(String[]args){
        int[] grades = {80, 72, 90, 65, 75, 88, 74};
        int passed = 0;
        int failed = 0;

        for (int x = 0; x < grades.length; x++) {
            if (grades[x] >= 75) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Number of students who passed: " + passed);
        System.out.println("Number of students who failed: " + failed);
    }
}