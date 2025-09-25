package Principal;

public class Principal {
	
	public static void main(String[] args) {
		
		Empresa emp1 = new Empresa();
		Trabajador t1 = new Trabajador("Miguel", 1000);
		Trabajador t2 = new Trabajador("Juan", 1100);
		Trabajador t3 = new Trabajador("Tomas", 900);
		Trabajador t4 = new Trabajador("Alejandro", 950);
		
		emp1.agregarTrabajador(t1.getNombre(), t1.getSalarioB());
		emp1.agregarTrabajador(t2.getNombre(), t2.getSalarioB());
		emp1.agregarTrabajador(t3.getNombre(), t3.getSalarioB());
		emp1.agregarTrabajador(t4.getNombre(), t4.getSalarioB());
		
		emp1.asignarDias(t1.getNombre(), 0);
		emp1.asignarDias(t2.getNombre(), 0);
		emp1.asignarDias(t3.getNombre(), 21);
		emp1.asignarDias(t4.getNombre(), 0);
		
		System.out.println("Posición: [" + emp1.buscarTrabajador(t3.getNombre()) + "]");
		System.out.println("Menor Salario: [" + emp1.menorSalario() + "]");
		System.out.println("Menor Salario Posición: [" + emp1.posicionSalario() + "]");
		
		emp1.eliminarTrabajador(0);
		
		emp1.agregarProyectos("Proyecto");
		
		emp1.generarDatos();
		
		emp1.agregarHoras(1, 7, 135);
		System.out.println("Horas Totales Proyecto 2: " + emp1.horasTotalesProyecto(1));
		System.out.println("Horas Totales: " + emp1.horasTotales());
		System.out.println("Horas Mes 4: " + emp1.horasTotalesMes(4));
		
	}

}
