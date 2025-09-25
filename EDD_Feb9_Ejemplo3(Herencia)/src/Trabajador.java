
public class Trabajador {
	
	protected String nombre; //Protected(atributos y métodos): se puede acceder desde la clase que se declara y desde las clases que heredan
	protected double sb;
	protected int dt;
	
	
	public Trabajador(String nombre, double sb, int dt) {
//		super();
		this.nombre = nombre;
		this.sb = sb;
		this.dt = dt;
	}
	
	public double salario() {
		return sb*dt/24;
	}

}



class TrabajadorLimpieza extends Trabajador{

	private double norma;
	private double cump;
	
	public TrabajadorLimpieza(String nombre, double sb, int dt, double norma, double cump) {
		super(nombre, sb, dt);
		this.norma = norma;
		this.cump = cump;
	}
	
	public double salario(){ 
		return super.salario()+super.salario()*0.1*cump/norma; 
	}
}
	

