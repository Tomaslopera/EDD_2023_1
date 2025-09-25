package Principal;

public class Calculadora {
	
	static public int mcd(int x, int y) {
		
		while (x != y) {
			if (x > y) {
				x -= y;
			} else {
				y -= x;
			}
		}
		return x;
	}
	
	static public int factorial(int n) {
		int f = 1;
		for (int i = 2; i <= n; i++) {
			f*=i;
		}
		return f;
	}
	
	public static void main(String[] args) {
		
		Calculadora c = new Calculadora();
		int a = c.mcd(20, 24);
		System.out.println("MCD: " + a);
		int b = c.factorial(5);
		System.out.println(b);
		
		System.out.println(Calculadora.mcd(50, 3450));
		
	}
	
}


