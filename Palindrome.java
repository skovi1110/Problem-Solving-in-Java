package basicjava;
import java.util.*;
public class Palindrome {

	public static void main(String[] args) {
		
		Scanner in=new Scanner(System.in);
		System.out.println("Enter a  Number :");
		int n=in.nextInt();
		int r=0;
		
		while(n!=0) {
				int last=n%10;
				r=r*10+1;
				n=n/10;
				
			}
			if(n==n) {
				System.out.println("It is a Palindrome Number");
			}
			else {
				System.out.println("It is not a Palindrome Number");
			}
	}

}

