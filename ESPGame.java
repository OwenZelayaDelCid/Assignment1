/*
 * Class: CMSC203 
 * Instructor: Gregory Grinberg
 * Description: public class is ESP game the main is the whole program
 * also it is 
 * 
 * Due: 9/15/2025
 * Platform/compiler:Eclipse
 * I pledge that I have completed the programming assignment 
* independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Owen Zelaya Del cid
*/

import java.util.Scanner;//the import statements
import java.util.Random;
import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;

public class ESPGame{//public class should be the same as file name
	public static void main(String[] args) throws IOException {
		final int TOTAL_GUESSES=3; //constants for guesses, file name, and results
		Scanner keyboard= new Scanner(System.in);//the scanner keyboard
		Random rand= new Random();
		
		boolean Replay=true;
		int correctGuesses=0;
		System.out.println("CMSC203 Assignment1: Test your ESP skils!");
		System.out.println("welcome to ESP - extrasensory perception!");
		while(Replay) {//while loop will loop until user chooses to exist
			System.out.println("Choose one of the 4 options");//the menu
			System.out.println("1- read and display first 16 colors");
			System.out.println("2- read and display first 10 colors");
			System.out.println("3- read and display first 5 colors");
			System.out.println("4- Exit program");
			System.out.println("Enter the option: ");
			int choice=keyboard.nextInt();
			keyboard.nextLine();
			
			if(choice==4) {
				break;
			}
			System.out.print("Enter the filename:");
			final String FILE_NAME=keyboard.nextLine();
			
			File file= new File(FILE_NAME);
			Scanner fileScanner= new Scanner(file);
			
			final String COLOR_1= fileScanner.nextLine();
			final String COLOR_2= fileScanner.nextLine();
			final String COLOR_3= fileScanner.nextLine();
			final String COLOR_4= fileScanner.nextLine();
			final String COLOR_5= fileScanner.nextLine();
			final String COLOR_6= fileScanner.nextLine();
			final String COLOR_7= fileScanner.nextLine();
			final String COLOR_8= fileScanner.nextLine();
			final String COLOR_9= fileScanner.nextLine();
			final String COLOR_10= fileScanner.nextLine();
			final String COLOR_11= fileScanner.nextLine();
			final String COLOR_12= fileScanner.nextLine();
			final String COLOR_13= fileScanner.nextLine();
			final String COLOR_14= fileScanner.nextLine();
			final String COLOR_15= fileScanner.nextLine();
			final String COLOR_16= fileScanner.nextLine();
			fileScanner.close();
			
			int limit=0;//the amount displayed depending on choice
			if(choice==1) limit=16;
			else if(choice==2) limit=10;
			else if(choice==3) limit=5;
			
			System.out.println("there are 16 colors from the file:");
			if (limit >=1) System.out.println("1 "+COLOR_1);
			if (limit >=2) System.out.println("2 "+COLOR_2);
			if (limit >=3) System.out.println("3 "+COLOR_3);
			if (limit >=4) System.out.println("4 "+COLOR_4);
			if (limit >=5) System.out.println("5 "+COLOR_5);
			if (limit >=6) System.out.println("6 "+COLOR_6);
			if (limit >=7) System.out.println("7 "+COLOR_7);
			if (limit >=8) System.out.println("8 "+COLOR_8);
			if (limit >=9) System.out.println("9 "+COLOR_9);
			if (limit >=10) System.out.println("10 "+COLOR_10);
			if (limit >=11) System.out.println("11 "+COLOR_11);
			if (limit >=12) System.out.println("12 "+COLOR_12);
			if (limit >=13) System.out.println("13 "+COLOR_13);
			if (limit >=14) System.out.println("14 "+COLOR_14);
			if (limit >=15) System.out.println("15 "+COLOR_15);
			if (limit >=16) System.out.println("16 "+COLOR_16);
			
			correctGuesses=0;
			for(int round=1; round<=TOTAL_GUESSES; round++) {
				System.out.println("\nRound "+round);
				System.out.println("I am thinking of a color.");
				System.out.println("Is it one of the listed colors above?");
				System.out.print("Enter your guess: ");
				String guess = keyboard.nextLine();
				
				int randNum= rand.nextInt(limit)+1;
				String chosenColor= "";
				
				if(randNum==1) chosenColor =COLOR_1;
				else if(randNum==2) chosenColor =COLOR_2;
				else if(randNum==3) chosenColor =COLOR_3;
				else if(randNum==4) chosenColor =COLOR_4;
				else if(randNum==5) chosenColor =COLOR_5;
				else if(randNum==6) chosenColor =COLOR_6;
				else if(randNum==7) chosenColor =COLOR_7;
				else if(randNum==8) chosenColor =COLOR_8;
				else if(randNum==9) chosenColor =COLOR_9;
				else if(randNum==10) chosenColor =COLOR_10;
				else if(randNum==11) chosenColor =COLOR_11;
				else if(randNum==12) chosenColor =COLOR_12;
				else if(randNum==13) chosenColor =COLOR_13;
				else if(randNum==14) chosenColor =COLOR_14;
				else if(randNum==15) chosenColor =COLOR_15;
				else if(randNum==16) chosenColor =COLOR_16;
				
				System.out.println("I was thinking of "+chosenColor+".");
				if(guess.equalsIgnoreCase(chosenColor)) {
					correctGuesses++;
				}
			}
		//ask to go again
		System.out.println("Game Over");
		System.out.println("You guessed "+correctGuesses+" out of "+TOTAL_GUESSES+".");
				
		
		System.out.println("\nWould you like to continue? Type yes/no: ");
		String again= keyboard.nextLine();
		if (again.equalsIgnoreCase("No")) {
			Replay= false;
			}
			
			
		}	
		//collect info
		System.out.print("\nEnter your name: ");
		String name= keyboard.nextLine();
				
		System.out.print("Describe yourself: ");
		String description= keyboard.nextLine();
		
		System.out.print("Due Date: ");
		String dueDate= keyboard.nextLine();
		
		System.out.println("Username: "+name);
		System.out.println("User Description: "+description);
		System.out.print("Date: "+dueDate);
		
		PrintWriter writer= new PrintWriter("ESPGameResults.txt");//print to file
		writer.println("Game Over");
		writer.println("You guessed "+correctGuesses+" out of "+TOTAL_GUESSES+".");
		writer.println("Due Date: "+dueDate);
		writer.println("Username: "+name);
		writer.println("User Description "+description);
		writer.println("Date: "+dueDate);
		writer.close();
		keyboard.close();
	}
}
