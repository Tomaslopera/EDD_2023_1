package Principal;

public class Ejemplar {
	
	private String codigo;
	private boolean disponible;
	private boolean existencia;

	public Ejemplar(String codigo, boolean disponible, boolean existencia) {
		super();
		this.codigo = codigo;
		this.disponible = disponible;
		this.existencia = existencia;
	}

	public String getCodigo() {
		return codigo;
	}
	
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	
	public boolean isDisponible() {
		return disponible;
	}
	
	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	
	public boolean isExistencia() {
		return existencia;
	}
	
	public void setExistencia(boolean existencia) {
		this.existencia = existencia;
	}

	@Override
	public String toString() {
		return "Ejemplar [codigo=" + codigo + ", disponible=" + disponible + ", existencia=" + existencia + "]";
	}
	
	

}
