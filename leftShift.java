package ArraysExamples;
import java.util.Scanner;

public class leftShift {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
	    int n=s.nextInt();
	   int[]arr=new int[n];
	   
	   for(int i=0;i<n;i++) {
		   arr[i]=s.nextInt();
	   }
	   int first=arr[0];
	   for(int i=0;i<n-1;i++) {
		   arr[i]=arr[i+1];
		   
	   }
	   arr[n-1]=first;
	   for(int i=0;i<n;i++) {
		   System.out.println(arr[i]);
	   }
	    
		

	}

}
