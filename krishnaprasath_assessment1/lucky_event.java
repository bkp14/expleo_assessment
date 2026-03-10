package krishnaprasath_assessment1;
import java.util.Scanner;
public class lucky_event {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int arr[] = new int[n];
		for(int i=0;i<n;i++) {
			
			arr[i] = sc.nextInt();
			if(arr[i]<1000||arr[i]>9999) {
				System.out.println("enter valid input");
				break;
			}
		}
		for(int i=0;i<n;i++) {
			
			int sum=0;
			
			int m =arr[i];
			
			while(m>0||sum>9) {
				if(m==0) {
					m=sum;
					sum=0;
				}
				sum+=m%10;
				m/=10;
			}
			
			
			
			if(sum==7) {
				System.out.println("first price is to token no:"+arr[i]);
			}
			else if(sum==5) {
				System.out.println("second price is to token no:"+arr[i]);

			}
			else if(sum==3) {
				System.out.println("third price is to token no:"+arr[i]);

			}
			
		}
		
	}

}
