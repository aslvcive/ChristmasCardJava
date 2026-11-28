
public class ChristmasTree {

	public static void main(String[] args) {
		int height = 5;

		// Top triangle (leaves)
		for (int i = 1; i <= height; i++) {
			// Print spaces before stars
			for (int j = height - i; j > 0; j--) {
				System.out.print(" ");
			}
			// Print stars
			for (int k = 1; k <= (2 * i - 1); k++) {
				System.out.print("*");
			}
			System.out.println();
		}

		// Bottom trunk
		for (int i = 1; i <= 2; i++) {
			for (int j = 1; j < height; j++) {
				System.out.print(" ");
			}
			System.out.println("*");
		}

		System.out.println();
		System.out.println("To Ma'am Deguzman,");
		System.out.println("We would like to express our sincere appreciation for your");
		System.out.println("time, effort, and dedication in teaching our Computer Programming class");
		System.out.println(
				"Thank you for sharing your knowledge, guiding us through our lessons, and being patient with us.");
		System.out.println(
				"Your kindness, understanding, and willingness to teach have made a difference in our classroom");
		System.out.println("We are grateful for the opportunity to learn from you.");
		System.out.println("From Lamusao, Nulud, and Suringa ❤");
	}
}