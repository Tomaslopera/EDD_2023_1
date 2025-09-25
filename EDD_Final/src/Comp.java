import java.util.Comparator; // Comparadores

public class Comp implements Comparator<Persona2>{
	
	// NOMBRE
	
	@Override
	public int compare(Persona2 o1, Persona2 o2) {
		// TODO Auto-generated method stub
		return o1.getNombre().compareTo(o2.getNombre());
	}
		
}

class CompEdad implements Comparator<Persona2>{
	
	// EDAD
	
	@Override
	public int compare(Persona2 o1, Persona2 o2) {
		// TODO Auto-generated method stub
		return o1.getEdad() - o2.getEdad();
	}
	
}

class Comp2 implements Comparator<Persona2>{
	
	private String tipo;

	public Comp2(String tipo) {
		this.tipo = tipo;
	}
	
	// NOMBRE CON TIPO
	
	@Override
	public int compare(Persona2 o1, Persona2 o2) {
		if (tipo.compareTo("nombre") == 0)
			return o1.getNombre().compareTo(o2.getNombre());
		else
			return o1.getEdad() - o2.getEdad();
	}
}

class Comp3 implements Comparator<Persona2> {
	
	// COMPARACIÓN DE BOOLEANOS
		// 1. DISCPACITADOS
		// 2. EMBARAZADOS
	
	@Override
	public int compare(Persona2 o1, Persona2 o2) {
			int i = - Boolean.compare(o1.isFisico(), o2.isFisico());
			if (i==0) {
				return - Boolean.compare(o1.isEmbarazada(), o2.isEmbarazada());
			}
			return i;
		}
		
}
