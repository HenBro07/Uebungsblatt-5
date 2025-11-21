package h3;

public class H3_main {
	public static void main (String[] args) {
		int[][] einheiten = {{50000,20000,10000,5000,2000,1000,500,200,100,50,20,10,5,2,1},{0,0,0,0,0,0,0,0,0,0,0,0,0,0,0}};
		int input = 208;
		int temp;
		for (int i = 0; i < einheiten[0].length; i++) {
			if (einheiten[0][i] <= input) {
				int x = 1;
				temp = einheiten[0][i];
				while (input >= temp * x) {
					x += 1;
				}
				einheiten[1][i] = x-1;
				input -= (x-1)*temp;
			}
		}
		for (int i = 0; i < einheiten[1].length; i++) {
			System.out.println(einheiten[1][i]);
		}
	}
}
