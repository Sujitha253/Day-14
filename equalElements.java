package ArraysExamples;
import java.util.Scanner;
public class equalElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int[]arr=new int[n];
        boolean isEqual=false;
        for(int i=0;i<n;i++) {
        	arr[i]=s.nextInt();
        }
       
        	if(arr.length>=0) {
        		if(arr[0]==arr[n-1]) {
        		   isEqual=true;
        	}
        	if(isEqual) {
        		System.out.println("true");
        	}
        	else {
        		System.out.println("false");
        	}
        	}
        	
        
	}
	}


