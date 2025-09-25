package Principal;

public class Trabajador {
	
	private String nombre;
	private double salarioB;
	private int diasT;
	static final int cantDias = 24; 

	public Trabajador(String nombre, double salarioB) {
		super();
		this.salarioB = salarioB;
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getSalarioB() {
		return salarioB;
	}

	public void setSalarioB(double salarioB) {
		this.salarioB = salarioB;
	}

	public int getDiasT() {
		return diasT;
	}

	public void setDiasT(int diasT) {
		this.diasT = diasT;
	}

	public double calcularSalario() {
		return Math.round(salarioB * diasT/cantDias);
	}

}
