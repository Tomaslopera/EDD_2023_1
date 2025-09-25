package Principal;
import java.util.*;

public class Alcancia {
	Scanner sc = new Scanner(System.in);
	
	private int moneda1;
	private int moneda2;
	private int moneda3;
	private int moneda4;
	private int moneda5;
	private int total;
	
	public Alcancia(int moneda1, int moneda2, int moneda3, int moneda4, int moneda5, int total) {
		super();
		this.moneda1 = 0;
		this.moneda2 = 0;
		this.moneda3 = 0;
		this.moneda4 = 0;
		this.moneda5 = 0;
		this.total = 0;
	}

	public int getMoneda1() {
		return moneda1;
	}

	public void setMoneda1(int moneda1) {
		this.moneda1 = moneda1;
	}

	public int getMoneda2() {
		return moneda2;
	}

	public void setMoneda2(int moneda2) {
		this.moneda2 = moneda2;
	}

	public int getMoneda3() {
		return moneda3;
	}

	public void setMoneda3(int moneda3) {
		this.moneda3 = moneda3;
	}

	public int getMoneda4() {
		return moneda4;
	}

	public void setMoneda4(int moneda4) {
		this.moneda4 = moneda4;
	}

	public int getMoneda5() {
		return moneda5;
	}

	public void setMoneda5(int moneda5) {
		this.moneda5 = moneda5;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}
	
	public void agregarMonedas() {
		System.out.println("¿Qué moneda desea agregar? \n"
				+ "1. 50 \n"
				+ "2. 100 \n"
				+ "3. 200 \n"
				+ "4. 500 \n"
				+ "5. 1000");
		int x = sc.nextInt();
		int y = 0;
		
		if(x == 1) {
			System.out.println("¿Cuantas monedas desea agregar?");
			y = sc.nextInt();
			this.total += 50 * y;
			this.moneda1 += y;
		} else if (x == 2) {
			System.out.println("¿Cuantas monedas desea agregar?");
			y = sc.nextInt();
			this.total += 100 * y;
			this.moneda2 += y;
		} else if (x == 3) {
			System.out.println("¿Cuantas monedas desea agregar?");
			y = sc.nextInt();
			this.total += 200 * y;
			this.moneda3 += y;
		} else if (x == 4) {
			System.out.println("¿Cuantas monedas desea agregar?");
			y = sc.nextInt();
			this.total += 500 * y;
			this.moneda4 += y;
		} else if (x == 5) {
			System.out.println("¿Cuantas monedas desea agregar?");
			y = sc.nextInt();
			this.total += 1000 * y;
			this.moneda5 += y;
		} else {
			System.out.println("Valor INCORRECTO");
		}
	}

	public void toImprimir() {
		System.out.println("Alcancia [Moneda de 50: " + this.moneda1 + ", Moneda de 10: " + this.moneda2 + ", Moneda de 200: "
				+ this.moneda3 + ", Moneda de 500: " + this.moneda4 + ", Moneda de 1000: " + this.moneda5 + ", Total: " + this.total + "]");
	}
	
//	public String toString() {
//		return "Alcancia [Moneda de 50: " + this.moneda1 + ", Moneda de 10: " + this.moneda2 + ", Moneda de 200: "
//				+ this.moneda3 + ", Moneda de 500: " + this.moneda4 + ", Moneda de 1000: " + this.moneda5 + ", Total: " + this.total + "]";
//	}
	
}