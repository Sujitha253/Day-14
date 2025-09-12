package ArraysExamples;
import java.util.Scanner;

public class CheckForNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int[]arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		if(arr.length>=1) {
		if(arr[0]==6 || arr[n-1]==6) {
		     System.out.println("True");
				
			}
		else {
			System.out.println("False");
		}
		}

	}

}
