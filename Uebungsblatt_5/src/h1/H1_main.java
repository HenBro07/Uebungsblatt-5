package h1;

public class H1_main {
	static int[] myArray = {1,2,3,4,5,6,7,8,9,10};
	public static void main (String[] args) {
		int[] temp = new int[myArray.length];
		for (int i = 1; i <= myArray.length; i++) {
			temp[i - 1] = myArray[myArray.length - i];
		}
		myArray = temp;
		for (int i = 1; i <= myArray.length; i++) {
			System.out.println(myArray[i-1]);
		}
	}
}
