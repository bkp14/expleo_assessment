package krishnaprasath_assessment1;
import java.util.*;
public class perfectnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		for(int i=1;i<n;i++) {
			
			if(n%i==0) {
				sum+=i;
			}
		}
		if(sum==n) {
			System.out.print("it is a perfect number");
		}
		else {
			System.out.print("it is a not  perfect number");

		}
	}

}
