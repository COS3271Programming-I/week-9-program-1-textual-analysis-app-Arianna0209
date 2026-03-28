package week9;

import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;

public class TextualAnalysisAPP {
	
	// This program reads text from a text file and tells the user how many letters, words, and sentences there are.
	// Then it tells them the average number of letters per word and words per sentence.
	
	static Scanner datainput = new Scanner(System.in);
	public static void main(String[] args) throws FileNotFoundException {
		// Tell the user what the program does:
		System.out.println("This program reads text from a text file and tells you how many letters, words, and sentences there are."
				+ "\nThen it tells you the average number of letters per word and words per sentence.\n");
		
		// Set up scanner for the file:
		String fileName = "C:\\Users\\arian_a5ouxb2\\eclipse-workspace\\myproject\\src\\week9\\TextualAnalysisFile";
		File textFile = new File(fileName);
		Scanner textInput = new Scanner(textFile);
		
		// Declare variables:
		String line;
		double letterCount = 0;
		double wordCount = 0;
		double sentenceCount = 0;
		
		// Calculate the number of letters, words, and sentences by testing each character in the file:
		while (textInput.hasNextLine()) {
			line = textInput.nextLine();
			line = line.trim();
			System.out.println(line);
			
			for (int count = 0; count < line.length(); count++) {
				if ((line.charAt(count) >= 65 && line.charAt(count) <= 90) || 
						(line.charAt(count) >= 97 && line.charAt(count) <= 122)) {
					letterCount++;
				}
				if ((line.charAt(count) == 32) && (line.charAt(count-1) != 32)) {
					wordCount++;
				}
				if (line.charAt(count) == 33 || line.charAt(count) == 63 || line.charAt(count) == 46) {
					wordCount++;
					sentenceCount++;
				}
				
			}
			
		}
		
		// Close the scanner:
		textInput.close();
		
		// Print the results:
		System.out.format("\nThere are %.0f letters in the text file, %.0f words, and %.0f sentences.",
				letterCount, wordCount, sentenceCount);
		
		// Calculate the ratios
		double lettersPerWord, wordsPerSentence;
		lettersPerWord = letterCount/wordCount;
		wordsPerSentence = wordCount/sentenceCount;
		
		// Print the ratios:
		System.out.format("\nThere are an average of %.1f letters per word, and an average of %.1f words per sentence.",
				lettersPerWord, wordsPerSentence);
		
		// Tell the user the program is finished:
		System.out.println("\n\nProgram ended.");
		
	
	}

}
