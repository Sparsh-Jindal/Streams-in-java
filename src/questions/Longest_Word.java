package questions;

import java.util.Arrays;

public class Longest_Word {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String sentence = "Hello Sir ! my name is Sparsh Jindal";

		String longestWord = Arrays.stream(sentence.split(" ")).reduce((a, b) -> a.length() >= b.length() ? a : b)
				.orElse("Error");

		System.out.println("Longest word: " + longestWord);

//		String sentence="";
//		
//		String arr[]=sentence.split(" ");
//		
//		String longest=arr[0];
//		if(longest.length()==0) System.out.println("Error");
//
//		for(int i=1;i<arr.length;i++) {
//			if(longest.length()<arr[i].length()) {
//				longest=arr[i];
//			}
//		}
//		System.out.println(longest);
	}
}
