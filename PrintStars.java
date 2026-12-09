/**
 * Provides methods to print a number of stars.
 */
public class PrintStars {

    /**
     * Prints 5 stars
     */
    public void print5Stars() {
        for (int i = 0; i < 5; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
/**
 *
 * Prints a random amount of stars
 */
    public void printRandomStars(int number){
        
        for (int i = 0; i < number; i++){
            System.out.print("*");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        PrintStars runner = new PrintStars();
        runner.print5Stars();
        runner.printRandomStars(9);
    }
}
