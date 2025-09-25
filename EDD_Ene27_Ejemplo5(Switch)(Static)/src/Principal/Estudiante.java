package Principal;
import java.util.*;

public class Estudiante {
	Scanner sc = new Scanner(System.in);
	
	private double nota1;
	private double nota2;
	private double nota3;
	public static int cantE;

	public Estudiante(double nota1, double nota2, double nota3) {
		super();
		cantE++;
		this.nota1 = nota1;
		this.nota2 = nota2;
		this.nota3 = nota3;
	}



	public static int getCantE() {
		return cantE;
	}

	public int promedio(double nota1, double nota2, double nota3) {
		
		int promedio;
		promedio = (int) ((nota1 + nota2 + nota3)/3);
		return Math.round(promedio);
	}

	public void resultado() {
		
		int x =	promedio(nota1, nota2, nota3);
		
		switch(x){
			case 5:{
				System.out.println("Nota: B");
				break;
			}
			case 4:{
				System.out.println("Nota: B");
				break;
			}
			case 3:{
				System.out.println("Nota: R");
				break;
			}
			case 2:{
				System.out.println("Nota: M");
				break;
			}
			default:{
				System.out.println("Nota NO aplica");
				break;
			}
		}
		
	}	

}
