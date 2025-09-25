package Principal;

import java.util.ArrayList;
import java.util.Iterator;

public class ArbolB<E extends Comparable<E>> {
	
	protected NodoB<E> raiz;

	public ArbolB(NodoB<E> raiz) {
		super();
		this.raiz = raiz;
	}

	public NodoB<E> getRaiz() {
		return raiz;
	}

	public void setRaiz(NodoB<E> raiz) {
		this.raiz = raiz;
	}
	
	//	Preorden
	
	public void preorden() {
		ArrayList<E> a = new ArrayList<E>();
		preordenRecursivo(raiz, a);
		System.out.println(a);
	}
	
	public void preordenRecursivo(NodoB<E> nodo, ArrayList<E> a) {
		if (nodo == null)
			return;
		a.add(nodo.getLlave());
		preordenRecursivo(nodo.hijoIzq, a);
		preordenRecursivo(nodo.hijoDer, a);
	}
	
	//	Inorden
	
	public void inorden() {
		ArrayList<E> a = new ArrayList<E>();
		inordenRecursivo(raiz, a);
		System.out.println(a);
	}
	
	public void inordenRecursivo(NodoB<E> nodo, ArrayList<E> a) {
		if (nodo != null) {
			inordenRecursivo(nodo.getHijoIzq(), a);
			a.add(nodo.getLlave());
			inordenRecursivo(nodo.getHijoDer(), a);
		}
	}
	
	// Inorden Retorno
	
	public ArrayList<E> inorden1() {
		ArrayList<E> a = new ArrayList<E>();
		inordenRecursivo1(raiz, a);
		return a;
	}
	
	public ArrayList<E> inordenRecursivo1(NodoB<E> nodo, ArrayList<E> a) {
		if (nodo != null) {
			inordenRecursivo1(nodo.getHijoIzq(), a);
			a.add(nodo.getLlave());
			inordenRecursivo1(nodo.getHijoDer(), a);
		}
		return a;
	}
	
	//	Postorden

	public void postorden() {
		ArrayList<E> a = new ArrayList<E>();
		postordenRecursivo(raiz, a);
		System.out.println(a);
	}

	public void postordenRecursivo(NodoB<E> nodo, ArrayList<E> a) {
		if (nodo != null) {
			postordenRecursivo(nodo.getHijoIzq(), a);
			postordenRecursivo(nodo.getHijoDer(), a);
			a.add(nodo.getLlave());
		}
	}
	
	public static ArrayList<Comparable> inordenDosArboles(AVL a, AVL b) {
		return merge(a.inorden1(), b.inorden1());
	}
	
	private static ArrayList<Comparable> merge(ArrayList<Comparable> a, ArrayList<Comparable> b) {
		ArrayList<Comparable> aux = new ArrayList<Comparable>();
		int i = 0, j = 0;
		boolean condicion = true;
		while (condicion) {
			if (i < a.size() && j < b.size() && a.get(i).compareTo(b.get(j))>0) {
				aux.add(b.get(j));
				j++;
			} else if (j < b.size() && i < a.size()) {
				aux.add(a.get(i));
				i++;
			} else if (j >= b.size()-1 && i < a.size()) {
				aux.add(a.get(i));
				i++;
			} else if (j < b.size() && i >= a.size()-1) {
				aux.add(b.get(j));
				j++;
			} else condicion = false;
		}
		return aux;
	}
	

	public static void main(String[] args) {
		
		NodoB<Integer> n1 = new NodoB<Integer>(10);
		NodoB<Integer> n2 = new NodoB<Integer>(7);
		NodoB<Integer> n3 = new NodoB<Integer>(15);
		NodoB<Integer> n4 = new NodoB<Integer>(5);
		NodoB<Integer> n5 = new NodoB<Integer>(9);
		NodoB<Integer> n6 = new NodoB<Integer>(12);
		
		n3.setHijoIzq(n6);
		n2.setHijoIzq(n4);
		n2.setHijoDer(n5);
		n1.setHijoIzq(n2);
		n1.setHijoDer(n3);
		
		ArbolB<Integer> a = new ArbolB<Integer>(n1);
		a.preorden();
		System.out.println();
		
		a.inorden();
		System.out.println();
		
		a.postorden();
		System.out.println();
		
		System.out.println(n1.altura());
		
		System.out.println();
		
		System.out.println(n1.hojas());
		
	}

}
