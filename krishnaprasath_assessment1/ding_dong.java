package krishnaprasath_assessment1;
import java.util.*;
public class ding_dong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int s=sc.nextInt();
		int e=sc.nextInt();
		
		
		for(int i=s;i<=e;i++) {
			if(i%10==0) {
				System.out.print("dong"+" ");
			}
			else if(i%5==0) {
				System.out.print("ding"+" ");
			}
			else {
				System.out.print(i+" ");
			}
		}
	}

}
