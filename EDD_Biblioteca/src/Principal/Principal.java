package Principal;

import java.util.Arrays;

public class Principal {

	public static void main(String[] args) throws ENoExiste, EDisponibilidad, EPrestamos {
		
		Biblioteca2 b = new Biblioteca2();
		
		b.addLibro("A", "123", "A", "A", 0);
		b.addLibro("B", "132", "B", "B", 0);
		b.addLibro("C", "321", "C", "C", 0);
		b.addLibro("D", "231", "D", "D", 0);
		b.addLibro("E", "312", "E", "E", 0);
		
		b.addUsuario("A1", "123", "A1", "A1");
		b.addUsuario("A2", "132", "A2", "A2");
		b.addUsuario("A3", "312", "A3", "A3");
		b.addUsuario("A4", "213", "A4", "A4");
		
		b.addEjemplar("312");
		b.addEjemplar("312");
		b.addEjemplar("132");
		b.addEjemplar("132");
		b.addEjemplar("321");
		b.addEjemplar("321");
		b.addEjemplar("312");
		b.addEjemplar("312");
		
		
		String[] prestamo = {"E", "C", "B"};
		
		try {
			b.addPrestamo("123", prestamo);
		} catch (EPrestamos e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
		} catch (EDisponibilidad e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
		} catch (NullParameter e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
		} catch (EError e1) {
			// TODO Auto-generated catch block
			System.out.println(e1.getMessage());
		}
		
		System.out.println(b.getEjemDisponible("E"));
		
		System.out.println(b.busLibroTitulo("J"));
		
		try {
			System.out.println(b.busUsuario("213")); // CC
		} catch (EDisponibilidad e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		
	}

}
