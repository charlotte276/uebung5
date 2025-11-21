package h2;

public class H2_main {
	public static void main(String[] args) {
		
		int n = 299;
		int digits= 0;
		
		
		int [ ] a =  new int [9];
		
		int temp= n;
		
		
		if (temp ==0) {
			digits=1;
		}else {
		
		while (temp >0 ) {
			
			digits++;
			temp /= 10;
		}}
		
		
		
		temp =n;
		int index = a.length -1;
		
		while (temp>0) {
			a [index] = temp % 10;
			temp/=10;
			index--;
		}
		
		
		System.out.println("digits =" + digits);
		System.out.print("a = [");
		for (int value : a) {
			System.out.print(value + " ");
			
		}
		System.out.println ("]");
}}

