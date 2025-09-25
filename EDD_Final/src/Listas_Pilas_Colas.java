 import java.util.*;

public class Listas_Pilas_Colas {
	
	public Queue<Character> stringQueue(String s) { // Definir el tipo directamente
		Queue<Character> q = new LinkedList<Character>();
		
		for (int i = 0; i < s.length(); i++) {
			q.add(s.charAt(i)); // Convertir el string en un arreglo
		}
		
		return q;
	}
	
	public String printStack(Stack<Character> s){
		Stack<Character> stemp = (Stack<Character>)s.clone(); // Hacer una copia del Stack
		String result = "";
		
		while(!stemp.isEmpty())
			result = result + stemp.pop();
		
		return result;
	}
	
	public String codificar(String mensaje) {
		Queue<Character> q = stringQueue(mensaje);
		Stack<Character> s = invNoVocales(q);
		return printStack(s);
	}
	
	private Stack<Character> invNoVocales(Queue<Character> q) {
		Stack<Character> s = new Stack<Character>();
		Stack<Character> aux = new Stack<Character>();
		
		String vocales = "AEIOUaeiou";
		
		while(!q.isEmpty()) {
			while(!q.isEmpty() && !(vocales.contains(String.valueOf(q.peek()))))
				aux.push(q.poll());
			while(!aux.isEmpty())
				s.push(aux.pop());
			if(!q.isEmpty())
				s.push(q.poll());
		}
		
		return s;
	}

	public static void main(String[] args) {
		
		Comp2 compararPersona2 = new Comp2("nombre");
		Comp3 compararPersona = new Comp3();
		CompEdad compPersonasClass = new CompEdad();
		
		// Priority Queue
		
		PriorityQueue<Persona2> pq = new PriorityQueue<Persona2>(compararPersona);
		
//		PriorityQueue<Persona2> pq = new PriorityQueue<Persona2>();
		
		pq.add(new Persona2("Juan", 20, true, false));
		pq.add(new Persona2("Juan", 16, false , true));
		pq.add(new Persona2("Abel", 20, true, false));
		pq.add(new Persona2("Ana", 20, false, false));
		pq.add(new Persona2("Abel", 15, false, true));
		
		while(!pq.isEmpty())
			System.out.println(pq.poll());
		
		
		int N = 100;
		Integer p2 = 10;
		
		// ListIterator
		
		ArrayList<String> lista = new ArrayList<String>();
		lista.add("Pedro");
		lista.add("Olga");
		lista.add("Miguel");
		lista.add("Antonio");
		lista.add("Olga");
		lista.add("Olga");
		lista.add("Andres");
		lista.add("Olga");
		
		ArrayList<String> listatemp = (ArrayList<String>)lista.clone();
		
		for(int i = 0; i < listatemp.size(); i++)
			if(listatemp.get(i).compareTo("Olga")== 0)
				listatemp.remove(i);
		
		listatemp = (ArrayList<String>)lista.clone();
		ListIterator<String> it = listatemp.listIterator();
		String e;
		
		while(it.hasNext()) {
			e = it.next();
			if (e.compareTo("Olga") == 0)
				it.remove();
		}
		
		// ArrayList
		
		ArrayList<Integer> aList = new ArrayList<Integer>(); // Adicciona secuencialmente
		
		for (int i = 0; i < N; i++) {
			aList.add(i);
		}
		
		aList.add(p2);

		aList.remove(0);
		
		// LinkedList
		
		LinkedList<Integer> lList = new LinkedList<Integer>(); // Adicciona con nodos
		
		for (int i = 0; i < N; i++) {
			lList.add(i);
		}
		
		lList.add(p2);
		
//			Recorrer lista
//		 Con Iterator , solo podemos movernos en dirección hacia adelante usando su hasNext() y next() 
//		 método mientras con ListIterator , podemos recorrer la lista en cualquier dirección.
		
		ListIterator<Integer> iter = aList.listIterator(); 
		while (iter.hasPrevious())
			if(iter.previous().compareTo(0)==0){};
		while (iter.hasNext())
			System.out.println(iter.next());
		
		lList.remove(0);
	
		// Queue
		
		Queue<Integer> lQueue = new LinkedList<Integer>();
		
		for (int i = 0; i < N; i++) {
			lQueue.add(i);
		}
		
		lQueue.add(p2);
		
		lQueue.poll(); // Retornar y eliminar
		
		// Stack
		
		Stack<Integer> lStack = new Stack<Integer>();
		
		for (int i = 0; i < N; i++) {
			lStack.push(i);
		}
		
		lStack.push(p2);
		
		lStack.pop(); // Retornar y eliminar
		
		
	}
	
	/*	Parentesis asesoría
	
	public static boolean checkPar(String p) throws ErrorPosicion {
		Stack<Integer> s = new Stack<Integer>();
		Queue<Integer> q = new LinkedList<Integer>();
		for (int i = 0; i < p.length(); i++) {
			if (p.charAt(i) == '(')
				s.push(i);
			if (p.charAt(i) == ')')
				if (s.isEmpty())
					q.add(i);
				else
					s.pop();
		}
		
		if(!s.empty()) {
			for(int i = 0; i < s.size(); i++) {
				q.add(s.pop());
			}
			String string = "[";
			while(!q.isEmpty()) {
				string += q.poll() + ",";
			}
			string += "]";
			throw new ErrorPosicion("Error en las posiciones " + string);
		}
		
		return true;

	}

	
	
	Postfija e infija (Asesoría)
	
	public static String infixToPostfix(String operacion) {
        Map<String, Integer> prec = new HashMap<>();
        prec.put("*", 3);
        prec.put("/", 3);
        prec.put("+", 2);
        prec.put("-", 2);
        prec.put("(", 1);
        
        Stack<String> operadoresStack = new Stack<>();
        StringBuilder postfixList = new StringBuilder();
        String[] tokenList = operacion.split(" ");//le pasamps el 

        for (String token : tokenList) {
            if (token.matches("[A-Z0-9]+")) {
                postfixList.append(token).append(" ");
            } else if (token.equals("(")) {
            	operadoresStack.push(token);
            } else if (token.equals(")")) {
                String topToken = operadoresStack.pop();
                while (!topToken.equals("(")) {
                    postfixList.append(topToken).append(" ");
                    topToken = operadoresStack.pop();
                }
            } else {
                while (!operadoresStack.isEmpty() && 
                        prec.get(operadoresStack.peek()) >= prec.get(token)) {
                    postfixList.append(operadoresStack.pop()).append(" ");
                }
                operadoresStack.push(token);
            }
        }

        while (!operadoresStack.isEmpty()) {
            postfixList.append(operadoresStack.pop()).append(" ");
        }

        return postfixList.toString().trim();
    }
	
	String s = "S.ALLETOS BES TRATROR AMPRO CEUGINSO CI SAE. VENTERGU";
	
	Complist cod = new Complist();
	
	System.out.println(cod.codificar(s));
	
	String expression = "(a+b))((c*4)))(x";
	try {
		System.out.println(checkPar(expression));
	} catch (ErrorPosicion e) {
		// TODO Auto-generated catch block
		System.out.println(e.getMessage());
	} 
	System.out.println(parentesis(expression)); 
	
	
	System.out.println(" ");
	System.out.println(infixToPostfix("A * B + C * D"));	
	System.out.println(infixToPostfix("( A + B ) * C - ( D - E ) * ( F + G )"));
	*/
}
