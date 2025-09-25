package Principal;

public class Pruebas {
	
	private int peso, altura, masaMuscular;
	private boolean enfermedadC, hipertension;
	
	public Pruebas(int peso, int altura, int masaMuscular, boolean enfermedadC, boolean hipertension) {
		super();
		this.peso = peso;
		this.altura = altura;
		this.masaMuscular = masaMuscular;
		this.enfermedadC = enfermedadC;
		this.hipertension = hipertension;
	}

	public int getPeso() {
		return peso;
	}

	public void setPeso(int peso) {
		this.peso = peso;
	}

	public int getAltura() {
		return altura;
	}

	public void setAltura(int altura) {
		this.altura = altura;
	}

	public int getMasaMuscular() {
		return masaMuscular;
	}

	public void setMasaMuscular(int masaMuscular) {
		this.masaMuscular = masaMuscular;
	}

	public boolean isEnfermedadC() {
		return enfermedadC;
	}

	public void setEnfermedadC(boolean enfermedadC) {
		this.enfermedadC = enfermedadC;
	}

	public boolean isHipertension() {
		return hipertension;
	}

	public void setHipertension(boolean hipertension) {
		this.hipertension = hipertension;
	}
	
}
