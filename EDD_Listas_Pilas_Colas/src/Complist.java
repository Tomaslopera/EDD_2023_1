import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Stack;
import java.util.*;

public class Complist {
	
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
	
	// Parentesis
	
		public static boolean parentesis(String s) {
			int contador = 0;
			int i = -1;

			while (++i < s.length() && contador >= 0) {
				if (s.charAt(i) == '(')
					contador++;
				else if (s.charAt(i) == ')')
					contador--;
			}

			return (contador == 0);
		}
		
	// Parentesis asesoría
		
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
	
	// Postfija e infija (Asesoría)
		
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

	public static void main(String[] args) {
		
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
		
		Comp2 compararPersona2 = new Comp2("nombre");
		Comp3 compararPersona = new Comp3();
		CompEdad compPersonasClass = new CompEdad();
//		PriorityQueue<Persona2> pq = new PriorityQueue<Persona2>(compararPersona);
		
		PriorityQueue<Persona2> pq = new PriorityQueue<Persona2>();
		
		pq.add(new Persona2("Juan", 20, true, false));
		pq.add(new Persona2("Juan", 16, false , true));
		pq.add(new Persona2("Abel", 20, true, false));
		pq.add(new Persona2("Ana", 20, false, false));
		pq.add(new Persona2("Abel", 15, false, true));
		
		while(!pq.isEmpty())
			System.out.println(pq.poll());
		
		
		int N = 10000000;
		Integer p2 = 10;
		
		
		ArrayList<Integer> aList = new ArrayList<Integer>(); // Adicciona secuencialmente
		
		long inicio = System.currentTimeMillis();
		
		for (int i = 0; i < N; i++) {
			aList.add(i);
		}
		
		
		
		long fin = System.currentTimeMillis();
		
		aList.add(p2);
		
		inicio = System.currentTimeMillis();
		aList.remove(0);
		fin = System.currentTimeMillis();
		
		long time = fin - inicio;
		System.out.println("ArrayList :" + time);
		
		
		LinkedList<Integer> lList = new LinkedList<Integer>(); // Adicciona con nodos
		
//		inicio = System.currentTimeMillis();
		
		for (int i = 0; i < N; i++) {
			lList.add(i);
		}
		
//		fin = System.currentTimeMillis();
		
		lList.add(p2);
		
		//Recorrer lista
//		 Con Iterator , solo podemos movernos en dirección hacia adelante usando su hasNext() y next() 
//		 método mientras con ListIterator , podemos recorrer la lista en cualquier dirección.
		
		ListIterator<Integer> iter = aList.listIterator(); 
		while (iter.hasPrevious())
			if(iter.previous().compareTo(0)==0){};
		
		inicio = System.currentTimeMillis();
		lList.remove(0);
		fin = System.currentTimeMillis();
		
		time=fin-inicio;
		System.out.println("LinkedList: "+time);
		
		Queue<Integer> lQueue = new LinkedList<Integer>();
		
//		inicio = System.currentTimeMillis();
		
		for (int i = 0; i < N; i++) {
			lQueue.add(i);
		}
		
//		fin = System.currentTimeMillis();
		
		lQueue.add(p2);
		
		inicio = System.currentTimeMillis();
		lQueue.poll();
		fin = System.currentTimeMillis();
		
		time=fin-inicio;
		System.out.println("Queue: "+time);
		
		Stack<Integer> lStack = new Stack<Integer>();
		
//		inicio = System.currentTimeMillis();
		
		for (int i = 0; i < N; i++) {
			lStack.push(i);
		}
		
//		fin = System.currentTimeMillis();
		
		lStack.push(p2);
		
		inicio = System.currentTimeMillis();
		lStack.pop();
		fin = System.currentTimeMillis();
		
		time=fin-inicio;
		System.out.println("Stack: "+time);
		
	}

}
