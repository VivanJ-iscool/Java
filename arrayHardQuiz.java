/******************************************************************************
Name: Vivan J
Course Code: ICS3U0
Assignment Title: Arrays Assignment
Date Completed: Sunday, April 13th

Program Description: When this program is run, you will be prompted with a specific amount of questions, depending
on what the user inputs. These questions will vary in a number of categories that will essentially be random. Once
completed, you will receive a score based on the weight of each question and how many you got correct. This
program uses for loops plus arrays to initialize the program.

*******************************************************************************/
import java.util.Scanner;
public class arrayHardQuiz {
	public static void main(String[] args) {

		Scanner kb = new Scanner(System.in);

		String[] questions = new String[10]; //array storing questions
		String[] correctAnswers = new String[10]; //array storing right answers
		String[] userAnswers = new String[10]; //array storing inputs
		int[] points = {1,2,3,4,5,6,7,8,9,10}; //array storing point values per question

		// Assign questions
		questions[0] = "What is 10+6?";
		questions[1] = "What is Tom Brady known for?";
		questions[2] = "What is the invisible line surrounding the earth?";
		questions[3] = "What is another name for Great Britain?";
		questions[4] = "What is the most seen anime in 2026?";
		questions[5] = "What does FR stand for in text?";
		questions[6] = "What lens in science can give you an inverted image?";
		questions[7] = "What country holds the largest statue in the world?";
		questions[8] = "Can owls turn their heads 360 degrees? (true/false)";
		questions[9] = "What is the four letter rogue planet, that is 8x Jupiter's size and is considered as a joke, slang term today?";

		// Assign correct answers
		correctAnswers[0] = "16";
		correctAnswers[1] = "Football";
		correctAnswers[2] = "Equator";
		correctAnswers[3] = "United Kingdom";
		correctAnswers[4] = "One Piece";
		correctAnswers[5] = "For Real";
		correctAnswers[6] = "Concave";
		correctAnswers[7] = "India";
		correctAnswers[8] = "False";
		correctAnswers[9] = "Simp";

		int highestScore = 0; //used to output during the showing of results
		String playAgain;

		
		do { //end of instance if user yes to play again

			int score = 0; //used inside do while loop to reset the score each time user plays again

			// Ask user how many questions
			System.out.print("How many questions (1-10)? ");
			int numQuestions = kb.nextInt(); //declares and stores amount of questions user wants to finish
			kb.nextLine(); // removes new line to make sure numQuestions doesn't get skipped

			if (numQuestions > 10){
			    numQuestions = 10; //input sanitization (considering mistakes)
			} 
			
			if (numQuestions < 1) {
			    numQuestions = 1;//input sanitization (considering mistakes)
			} 

			// For Loop: ask questions only (no feedback yet)
			for (int i = 0; i < numQuestions; i++) {

				// Numbered question + point value displayed using concatenation
				System.out.println("\nQuestion " + (i + 1) + " (" + points[i] + " points):");
				System.out.println(questions[i]);
				
				userAnswers[i] = kb.nextLine().toLowerCase(); // Store user response
			}

			System.out.println("\n--- RESULTS ---"); //cool looking title for answers

			// FOR LOOP: Check answers and give feedback AFTER all questions
			for (int i = 0; i < numQuestions; i++) {

				// Response includes question number and user's answer
				System.out.print("Question " + (i + 1) + ": ");
				System.out.print("Your answer: " + userAnswers[i] + " --> ");

				// Check answer with corresponding index from points
				if (userAnswers[i].equalsIgnoreCase(correctAnswers[i])) { //correct even with caps on or off
					System.out.println("You are correct.");
					score += points[i]; //for final calculation
				}
				
				else {
					System.out.println("Sorry the correct answer was " + correctAnswers[i]); // If wrong, show correct answer
				}
			}

			// Final score
			System.out.println("\nFinal Score: " + score + "/55");

			// Calculate total possible score
			int maxScore = 0;
			for (int i = 0; i < numQuestions; i++) {
				maxScore += points[i];
			}

			double percent = (double) score / maxScore * 100; //calculates marks

			// Qualitative message (switch doesn't work because of ranges)
			if (percent >= 90) { //50 out of 55 or more
				System.out.println("You're a genius!");
			}
			else if (percent >= 80) {//more than 45 out of 55; less than 50/55
				System.out.println("You have the potential to be a teacher one day!");
			}
			else if (percent >= 50) {//28 out of 55 or more; less than 45/55
				System.out.println("Know your trivea better and you'll be set!");
			}
			else { //anything less than 28/55
				System.out.println("Keep practicing!");
			}

			
			if (score > highestScore) { // Track highest score if user plays multiple times
				highestScore = score;
			}

			System.out.println("Highest Score: " + highestScore); //outputs highest score

			
			System.out.print("Play again? (yes/no): "); // Ask to play again
			playAgain = kb.nextLine().toLowerCase();

		} while (playAgain.equals("yes")); //end of instance when user said yes to play again

		System.out.println("Goodbye"); //if user says no to play again
	}
}