package Principal;

import java.util.Arrays;
import java.util.Scanner;


class Estudiante{
    private String nombres;
    private String apellidos;
    private int edad;
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public String getNombres() {
        return nombres;
    }
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public Estudiante(String nombres, String apellidos, int edad) {
        super();
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.edad = edad;
    }
    
}

class Vacia extends Exception{
	
	public Vacia(String s) {
		super(s);
	}
	
}

public class RecEst {


    public static String[] cantidadMayoresEdad(Estudiante[] listaEstudiantes) throws Vacia {
    	if (listaEstudiantes.length == 0) throw new Vacia("La lista no tiene estudiantes");
    	String[] retorno = new String[0];
        return cantidadMayoresEdad(listaEstudiantes, 0, retorno);
        
    }  
    
    public static String[] cantidadMayoresEdad(Estudiante[] listaEstudiantes, int i, String[] retorno){
    	if (i == listaEstudiantes.length) {
    		return retorno;
    	}
    	if (listaEstudiantes[i].getEdad() >= 18) {
    		retorno = Arrays.copyOf(retorno, retorno.length + 1);
    		retorno[retorno.length - 1] = listaEstudiantes[i].getNombres() + " " + listaEstudiantes[i].getApellidos();
    	}
    	return cantidadMayoresEdad(listaEstudiantes, i + 1, retorno);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String l=in.nextLine();
        int t=0;
        if (l.compareTo("")!=0)
            t= Integer.parseInt(l);
        Estudiante[] listE = new Estudiante[t];
        for(int i=0;i<t;i++){
            l=in.nextLine();
            String[] a = l.split(" ");
            Estudiante e = new Estudiante(a[0], a[1],Integer.parseInt(a[2]));
            listE[i] = e;
        }        
        in.close();
		try {
			String[] nombres;
			nombres = RecEst.cantidadMayoresEdad(listE);
			for (String n:nombres)
		           System.out.println(n);
		} catch (Vacia e) {
			System.out.println(e.getMessage());
		}
    }

}