import java.time.Instant; // INSTANTE

import java.time.LocalDate; // FECHA
import java.time.LocalDateTime; // FECHA Y HORA
import java.time.LocalTime; // HORA
import java.time.Month; // INVOCAR MESES
import java.time.ZonedDateTime; // FECHA Y ZONA

import java.util.*;

public class Fechas {

	public static void main(String[] args) {

		System.out.println("La fecha actual es: " + LocalDate.now());
		System.out.println( "La hora actual es: " + LocalTime.now() );
		System.out.println( "La fecha y hora actuales son: " + LocalDateTime.now() );
		System.out.println( "El instante actual es: " + Instant.now() );
		System.out.println( "La fecha y hora actuales con zona horaria son: " + ZonedDateTime.now() );
		System.out.println( "Fecha de mi cumpleaños: " + LocalDate.of(2004, Month.MAY, 23) );
		
		System.out.println(new Date(2023, 2, 14, 16, 50));

	}

}
