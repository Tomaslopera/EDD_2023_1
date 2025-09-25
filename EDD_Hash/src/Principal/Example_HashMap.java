package Principal;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.SortedMap;

public class Example_HashMap {
	
	public static void main(String[] args) {
		
		String x = "Hola";
		System.out.println(x.hashCode());
		System.out.println();
		
		Integer i = 2;
		System.out.println(i.hashCode());
		System.out.println();
		
		HashMap<String, String> map = new HashMap<String, String>(); // HashMap < LLAVE, VALOR >
		map.put("1_4", "Alex");
		map.put("1_2", "Ana");
		map.put("1_3", "Juan");
		map.put("1_1", "Pedro");
		
		for (Map.Entry<String, String> m : map.entrySet()) {
			System.out.println(m.getKey() + " " + m.getValue());
		}
		
		System.out.println("----------------------");
		
		LinkedHashMap<String, String> lmap = new LinkedHashMap<String, String>();
		lmap.put("1_4", "Alex");
		lmap.put("1_2", "Ana");
		lmap.put("1_3", "Juan");
		lmap.put("1_1", "Pedro");
		
		for (Map.Entry<String, String> m : lmap.entrySet()) {
			System.out.println(m.getKey() + " " + m.getValue());
		}
		
		System.out.println();
		
		Persona2 p1 = new Persona2("Alex", 23);
		Persona2 p2 = new Persona2("Pedro", 27);
		Persona2 p3 = new Persona2("Juan", 20);
		Persona2 p4 = new Persona2("Ana", 18);
		
		HashMap<Integer, Persona2> mapP = new HashMap<Integer, Persona2>();
		
		mapP.put(3, p3);
		mapP.put(1, p1);
		mapP.put(2, p2);
		mapP.put(4, p4);
		
		for (Map.Entry<Integer, Persona2> m : mapP.entrySet()) {
			Persona2 aux = m.getValue();
			System.out.println(m.getKey() + ": " + aux.getNombre() + " " + aux.getEdad());
		}
		
		System.out.println();
		System.out.println(mapP);
		System.out.println();
		
		TreeMap<Integer, Persona2> mapT = new TreeMap<Integer, Persona2>();
		
		mapT.put(3, p3);
		mapT.put(1, p1);
		mapT.put(2, p2);
		mapT.put(4, p4);
		
		for (Map.Entry<Integer, Persona2> m : mapT.entrySet()) {
			Persona2 aux = m.getValue();
			System.out.println(m.getKey() + ": " + aux.getNombre() + " " + aux.getEdad());
		}
		
		SortedMap<Integer, Persona2> mapTS = new TreeMap<Integer, Persona2>(new Comparator<Integer>() { // Si se ingresan llaves repetidas lo reemplaza
				@Override
				public int compare(Integer o1, Integer o2) {
					return o2.compareTo(o1);				
				}
		});
		
		mapTS.put(3, p3);
		mapTS.put(1, p1);
		mapTS.put(2, p2);
		mapTS.put(4, p4);
		
		System.out.println("---------------------");
		
		for (Map.Entry<Integer, Persona2> m : mapTS.entrySet()) {
			Persona2 aux = m.getValue();
			System.out.println(m.getKey() + ": " + aux.getNombre() + " " + aux.getEdad());
		}
		
		System.out.println();
		System.out.println(mapTS);
		
	}

}
