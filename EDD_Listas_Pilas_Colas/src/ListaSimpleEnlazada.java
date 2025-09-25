
public class ListaSimpleEnlazada <E extends Comparable<E>>{
	
	private NodoL<E> head;

	public NodoL<E> getHead() {
		return head;
	}

	public void setHead(NodoL<E> head) {
		this.head = head;
	}

	public ListaSimpleEnlazada(NodoL<E> head) {
		super();
		this.head = head;
	}
	
	public ListaSimpleEnlazada() {
		this.head = null;
	}
	
	public boolean isEmpty() {
		return head == null;
	}
	
	// Longitu de la lista
	
	public int length() {
		int l = 0;
		NodoL<E> temp = head;
		while(temp != null) {
			temp = temp.getNext();
			l++;
		}
		return l;
	}
	
	// Añadir al inicio
	
	public void addFirst(E x) {
		NodoL<E> newNodo = null;
		if(head != null) {
			newNodo = new NodoL<E>(head.getInfo());
			newNodo.setNext(head.getNext());
		} else {
			head = new NodoL<E>(x);
		}
		head.setInfo(x);
		head.setNext(newNodo);
	}
	
	public void printList() {
		NodoL<E> actual = head;
		while(actual != null) {
			System.out.print(actual.getInfo() + " ");
			actual = actual.getNext();
		}
	}
	
	public int getIndex(E x) {
		int i = 0;
		NodoL<E> temp = head;
		
		while(temp != null && ((Comparable<E>) temp.getInfo()).compareTo(x) != 0) {
			temp = temp.getNext();
			i++;
		}
		
		return((temp != null)? i : -1);

	}
	
	public NodoL<E> getNodo(int i){
		NodoL<E> temp = head;
		int j = -1;
		
		while(temp != null && ++j < i) {
			temp = temp.getNext();
		}
		
		return (temp != null)? temp : null;
	}
	
	// Insertar Nodo
	
	public void insertNodo(E x, int i) throws Exception {
		NodoL<E> temp = new NodoL<E>(x);

		if (i == 0) { // Insertar al principio de la lista
			temp.setNext(head);
			head = temp;
		} else { // Insertar en una posición intermedia o al final de la lista
			NodoL<E> actual = head;
			int contador = -1;
			while (++contador < i - 1 && actual.getNext() != null) {
				actual = actual.getNext();
			}
			if (contador == i - 1) { // Si se encontró la posición adecuada para insertar el nodo
				temp.setNext(actual.getNext());
				actual.setNext(temp);
			} else {
				throw new Exception("La posición indicada es mayor que el tamaño de la lista");
			}
		}
	}
	
	public void insertNodo1(E x, int pos) throws Exception{
		NodoL<E> temp = getNodo(pos - 1);
		
		if(temp == null)
			throw new Exception("La posicion no es valida");
		
		NodoL<E> nodoAnterior = new NodoL<E>(x);
		nodoAnterior.setNext(temp.getNext());
		temp.setNext(nodoAnterior);
	}
	
	// eliminarNodo
	
	public void eliminarNodo(int i) throws Exception {
		if (head == null) {
			throw new Exception("La lista está vacía");
		}

		if (i == 0) { // Eliminar el primer nodo de la lista
			head = head.getNext();
		} else {
			NodoL<E> temp = head;
			int contador = -1;
			while (++contador < i - 1 && temp.getNext() != null) {
				temp = temp.getNext();
			}
			if (contador == i - 1 && temp.getNext() != null) { // Si se encontró el nodo a eliminar
				temp.setNext(temp.getNext().getNext());
			} else {
				throw new Exception("La posición indicada es mayor que el tamaño de la lista o está fuera de rango");
			}
		}
	}
	
	public void eliminarNodo1(int pos) throws Exception{
		NodoL<E> temp = getNodo(pos);
		
		if(temp == null)
			throw new Exception("La posicion no es valida");
		
		NodoL<E> nodoAnterior = getNodo(pos - 1);
		
		nodoAnterior.setNext(temp.getNext());
	}
	
	public static void main(String[] args) {
		
		ListaSimpleEnlazada<Integer> lista = new ListaSimpleEnlazada<Integer>();
		lista.addFirst(5);
		lista.addFirst(1);
		lista.addFirst(2);
		lista.addFirst(3);
		lista.addFirst(4);
		
		lista.printList();
		
		System.out.println("");
		
		System.out.println(lista.getIndex(1));
		
		System.out.println(lista.getNodo(0));
		
		try {
			lista.insertNodo(6, 5);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
	
		lista.printList();
		
		System.out.println("");
		
		System.out.println(lista.getNodo(4));
		
		try {
			lista.eliminarNodo(3);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		
		lista.printList();
		
		System.out.println("");
		
		System.out.println(lista.getNodo(2));
		
	}
}

class NodoL <E>{
	
	private E Info;
	private NodoL<E> next;
	
	public E getInfo() {
		return Info;
	}
	
	public void setInfo(E info) {
		Info = info;
	}
	
	public NodoL<E> getNext() {
		return next;
	}
	
	public void setNext(NodoL<E> next) {
		this.next = next;
	}
	
	public NodoL(E info) {
		super();
		Info = info;
		next = null;
	}

	@Override
	public String toString() {
		return Info.toString();
	}
	
}

