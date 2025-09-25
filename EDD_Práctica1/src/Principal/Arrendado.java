package Principal;

public class Arrendado {
	
	private String idArrendado;
	private String idAvion;
	private double precio;
	private double impuesto;
	
	public static int arriendos = 0;
	
	public Arrendado(String idAvion, double precio, double impuesto) {
		super();
		this.idArrendado = "arrendado_" + ++arriendos;
		this.idAvion = idAvion;
		this.precio = precio;
		this.impuesto = impuesto;
	}
	
	

}
