package krishnaprasath_assessment1;

import java.util.Scanner;

public class pinnum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n3 = sc.nextInt();
		int f1 = n1, f2 = n2, f3 = n3;

		if (n1 < 100 || n1 > 999 || n2 < 100 || n2 > 999 || n3 < 100 || n3 > 999) {
			System.out.println("enter valid input");
			return;
		}

		int max = 0, max1 = 0, max2 = 0;

		while (n1 != 0) {
			int j = n1 % 10;
			if (j > max)
				max = j;
			n1 /= 10;
		}

		while (n2 != 0) {
			int j2 = n2 % 10;
			if (j2 > max1)
				max1 = j2;
			n2 /= 10;
		}

		while (n3 != 0) {
			int j3 = n3 % 10;
			if (j3 > max2)
				max2 = j3;
			n3 /= 10;
		}

		System.out.print(Math.max(max, Math.max(max1, max2)));

		int result = 0;
		int place = 1;

		while (f1 != 0 && f2 != 0 && f3 != 0) {
			int d1 = f1 % 10;
			int d2 = f2 % 10;
			int d3 = f3 % 10;

			int min = Math.min(d1, Math.min(d2, d3));
			result += min * place;

			f1 /= 10;
			f2 /= 10;
			f3 /= 10;
			place *= 10;
		}

		System.out.print(result);
	}
}
