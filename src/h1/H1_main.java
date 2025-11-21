package h1;

public class H1_main {
	public static void main(String[] args) {
		
		int [ ] myArray = {5, 6, 7, 10 }; 
		
		for (int i =0; i < myArray.length/2; i++) {
			
			int zwischenSpeicher = myArray[i];
			
			myArray[i] = myArray[myArray.length-1-i];
			
			myArray[myArray.length -1 -i]=zwischenSpeicher;
		}
   for (int wert : myArray) {
	   System.out.print (wert + " ");
   }
   
}}
