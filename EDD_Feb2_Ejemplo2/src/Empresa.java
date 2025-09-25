
public class Empresa {
	
	private int[][] proyecto = new int[20][12];
	private int[] suma = new int[20];

	public Empresa() {
		super();
	}
	
	public void agregarHoras(int i, int j, int hora) {
		proyecto[i][j] = hora;
	}
	
	public void generarDatos() {
		for (int i = 0; i < proyecto.length; i++) {
			for (int j = 0; j < 12; j++) {
				proyecto[i][j] = (int) (Math.random()*(200-150+1)+150);
				suma[i] += proyecto[i][j];
				
			}
		}
	}
	
	public void informacion(int i) {
			for (int j = 0; j < 12; j++) {
				System.out.println("[" + (i+1)+ "][" + (j+1) + "] = " + proyecto[i][j]);
			}
	}
	
	public int horasTotales(){
		int sumaHoras = 0;
		for (int i = 0; i < suma.length; i++) {
			sumaHoras += suma[i];
		}
		return sumaHoras;
	}

}
