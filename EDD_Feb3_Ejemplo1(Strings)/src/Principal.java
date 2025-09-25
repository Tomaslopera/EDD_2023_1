
public class Principal {

	public static void main(String[] args) {
		
//		Método char
		
		char[] nom={ 'A', 'n', 'a'};
		String nombre = new String (nom);
		
//		String Buffer
		
		StringBuffer nombre1 = new StringBuffer("Juan González");
		StringBuffer a = new StringBuffer(10);
		
//		Método para medir la longitud de un arreglo
		
		String b = "Juan González";
		int n = b.length(); // n recibe el valor de 13
		
//		char charAt(int index); Devuelve el caracter situado en la posicion index
		
		
//		Método substring
		
		String nombre2 = "Juan González"; 
		
		String apellido = nombre2.substring(5); // apellido se crea con "González" 
		System.out.println(apellido);
		String c = nombre2.substring(3,7); // c se crea con "n Go"
		System.out.println(c);
		
//		Método equals
		
//		boolean equals(String str) Compara los dos strings
//		boolean equalsIgnoreCase(String str) Compara ignorando mayúsculas y minúsculas
		
		 Boolean b1 = new Boolean(true);  
	     Boolean b2 = new Boolean(false);  
	        // method will give the result of equals method on b1,b2 to b3  
	         if(b1.equals(b2)){  
	             System.out.println("equals() method returns true");  
	         }  
	         else{  
	             System.out.println("equals() method returns false");  
	         }
		
//		Método compareTo
		
//		int compareTo(String str) Si la cadena es anterior devuelve un negativo, si es igual un 0 y si es posterior un positivo
//		int comparteToIgnoreCase(String str) Realiza la misma operacion ignorando mayusuclas y minusculas
		
		String str_Sample = "a";
        System.out.println("Compare To 'a' b is : " + str_Sample.compareTo("b"));
        str_Sample = "b";
        System.out.println("Compare To 'b' a is : " + str_Sample.compareTo("a"));
        str_Sample = "b";
        System.out.println("Compare To 'b' b is : " + str_Sample.compareTo("b"));
		
//      Método Concat
        
        String s1 = "Ana";
        String s2 = s1.concat(" Perez");
        // s2 recibe la cadena "Ana Perez"
        
	}
	
}
