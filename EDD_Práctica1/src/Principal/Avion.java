package Principal;

public class Avion {

	private String idAvion;
	private int cantEco;
	private int cantEje;
	private Arrendado arrendado;
	
	public static int aviones = 0;
	
	public Avion(int cantEco, int cantEje) {
		super();
		this.idAvion = "avion_" + ++aviones;
		this.cantEco = cantEco;
		this.cantEje = cantEje;
	}
	
	public Avion(int cantEco, int cantEje, double precio, double impuesto) {
		this.idAvion = "avion_" + ++aviones;
		this.cantEco = cantEco;
		this.cantEje = cantEje;
		this.arrendado = new Arrendado(this.idAvion, precio, impuesto);
	}

	public String getIdAvion() {
		return idAvion;
	}

	public void setIdAvion(String idAvion) {
		this.idAvion = idAvion;
	}

	public int getCantEco() {
		return cantEco;
	}

	public void setCantEco(int cantEco) {
		this.cantEco = cantEco;
	}

	public int getCantEje() {
		return cantEje;
	}

	public void setCantEje(int cantEje) {
		this.cantEje = cantEje;
	}

	public Arrendado getArrendado() {
		return arrendado;
	}

	public void setArrendado(Arrendado arrendado) {
		this.arrendado = arrendado;
	}
	
	
	
}
