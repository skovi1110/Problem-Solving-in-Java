package training;
import java.util.*;
public class Odd {

	public static void main(String[] args) {
		Scanner od=new Scanner(System.in);
		System.out.println("Enter a number:" );
		int n=od.nextInt();
		
		if(n%2!=0) {
			System.out.println("It is an Odd Number");
		}
		else {
			System.out.println("Not an Odd Number" );
		}

	}

}
