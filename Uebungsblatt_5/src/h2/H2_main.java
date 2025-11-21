package h2;

public class H2_main {
	static int n = 1001;
	static int digits = 1;
	static int[] a = {0,0,0,0,0,0,0,0,0};
	public static void main (String[] args) {
		String temp = String.valueOf(n);
		char[] temp2 = temp.toCharArray();
		digits = temp2.length;
		for (int i = 1; i <= temp2.length; i++) {
			a[a.length - i ] = temp2[temp2.length - i] - '0';
		}
		
		for (int i = 0; i < a.length; i++) {
			System.out.println(a[i]);
		}
		System.out.println("Digits:"+digits);
	}
}
