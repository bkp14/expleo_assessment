package krishnaprasath_assessment1;
import java.util.Scanner;
public class marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] =  new int[n];
    for(int i=0;i<n;i++) {
    	arr[i]=sc.nextInt();
    }
    for(int i=0;i<n;i++) {
    	
    	if(arr[i]%2==0) {
    		arr[i]=0;
    	}
    	else if(arr[i]%2!=0) {
    		arr[i]=1;
    	}
    	else if(arr[i]%8==0) {
    		arr[i]=2;
    	}
    	else if(arr[i]%10==3) {
    		arr[i]=3;
    	}
    	else if(arr[i]%9==0) {
    		arr[i]=4;
    	}
    }
    for(int i:arr) {
    	System.out.println(i+" ");
    }
	}

}
