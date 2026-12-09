/**
 * Provides constructor to initialize array of size 50
 */

public class Week9Lab {
	private int[] twos = new int[50];
	int evens = 2;
       

	public Week9Lab() {
		for (int i = 0; i < 50; i++) {
			twos[i] = evens;
			evens += 2;
		}
	}

	public void printEvens() {
		for (int g = 0; g < 50;) {
			System.out.print(twos[g] + " ");
			g++;
		}
	}

	public static void main(String[] args) {
		Week9Lab runner = new Week9Lab();
		runner.printEvens();

	}
}
	


