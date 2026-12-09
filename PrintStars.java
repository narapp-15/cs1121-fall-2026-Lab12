/**
 * Provides methods to print a number of stars.
 */
public class PrintStars {

    /**
     * Prints 5 stars.
     *
     */
    public void print5Stars() {
        for (int i = 0; i < 5; i++) {
            System.out.print("*");
        }
        System.out.println();
    }

/**
 * Prints a number of stars equal to integer input
 *
 * @param stars number of stars specified for printout
 */

    public void printStars(int stars) {
	    for (int i = 0; i < stars; i++) {
		    System.out.print("*");
	    }
	    System.out.println();
    }
    
    public static void main(String[] args) {
        PrintStars runner = new PrintStars();
        runner.print5Stars();
	runner.printStars(3);
        runner.printStars(-2); // Negative value has no effect	
    }
}
