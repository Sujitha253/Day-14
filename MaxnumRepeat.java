package ArraysExamples;
import java.util.Scanner;

public class MaxnumRepeat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int n=s.nextInt();
		int[]arr=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=s.nextInt();
		}
		int max=arr[0];
		for(int i=0;i<n;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		for(int i=0;i<n;i++) {
			arr[i]=max;
			System.out.println(arr[i]);
		}
           
	}

}
