package Principal;

import java.util.Arrays;

public class Proyecto {
	
	private String nombre;
	private int[] horasMes = new int[12];

	public Proyecto(String nombre) {
		super();
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setHorasMes(int h, int m) {
		if ((m-1) >= 0 && (m-1) < 12) {
			horasMes[(m-1)] = h;
		}
	}
	
	public int getHorasMes(int m) {
		return horasMes[m];
	}

	public int totalHoras() {
		int total = 0;
		for (int i = 0; i < horasMes.length; i++) {
			total += horasMes[i];
		}
		return total;
	}
}
