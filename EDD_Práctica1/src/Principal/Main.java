package Principal;
import java.util.*;

public class Main {
	
	public static void main(String[] args) throws EParametroNoValido, ENoEncontrado, ENoDisponibilidad {
		
		Aerolinia a = new Aerolinia();
		
		a.addAeropuerto("JFK", "New York", true);
		a.addAeropuerto("Miami Airport", "Miami", true);
		
		a.addAvion(50, 10);
		a.addAvion(40, 20);
		
		a.addVuelo(new Date(2023, 3, 10, 5, 35), new Date(2023, 3, 10, 8, 20), a.getAviones()[0], a.getAeropuertos()[0],
				a.getAeropuertos()[1], 50, 750);
		a.addVuelo(new Date(2023, 3, 10, 8, 35), new Date(2023, 3, 10, 11, 20), a.getAviones()[0], a.getAeropuertos()[1],
				a.getAeropuertos()[0], 50, 750);
		
		a.addCliente("Tomas", "Colombia", 0, new Date(2004, 3, 10), false);
		a.addCliente("Juliana", "Colombia", 0, new Date(2004, 6, 28), true);
		
		a.reservaCliente("Tomas", "vuelo_1", "ejecutiva");
		a.reservaCliente("Juliana","vuelo_2", "economica");
		a.reservaCliente("Juliana", "vuelo_2", "economica");
		
		System.out.println("El cliente con mas millas es: " + a.masMillas());
		
	}

}
