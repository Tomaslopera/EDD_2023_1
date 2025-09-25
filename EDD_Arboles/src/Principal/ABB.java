package Principal;

import java.util.ArrayList;

class ExceptionNodo extends Exception{
	public ExceptionNodo(String s) {
		super(s);
	}
}

public class ABB<E extends Comparable<E>> extends ArbolB<E>{

	public ABB(NodoB<E> raiz) {
		super(raiz);
	}
	
	//	Busqueda de un Nodo
	
	public NodoB<E> busqueda(E llave) throws ExceptionNodo {
		return busquedaRecursiva(llave, raiz);
	}

	public NodoB<E> busquedaRecursiva(E llave, NodoB<E> nodo) throws ExceptionNodo{
		if (nodo == null)
			throw new ExceptionNodo("No existe");
		if (llave.compareTo(nodo.getLlave())<0)
			return busquedaRecursiva(llave, nodo.getHijoIzq());
		if (llave.compareTo(nodo.getLlave())>0)
			return busquedaRecursiva(llave, nodo.getHijoDer());
		return nodo;
	}
	
	//	Insertar nodo
	
	public void insertar(E llave) throws ExceptionNodo {
		raiz = insertarRecursivo(new NodoB<E>(llave), raiz);
	}
	
	public void insertar(NodoB<E> nodo) throws ExceptionNodo {
		raiz = insertarRecursivo(nodo, raiz);
	}
	
	protected NodoB<E> insertarRecursivo(NodoB<E> nodo, NodoB<E> r) throws ExceptionNodo {
		if (r == null) {
			r = nodo;
		} else {
			if (nodo.getLlave().compareTo(r.getLlave())<0)
				r.setHijoIzq(insertarRecursivo(nodo, r.getHijoIzq()));
			if (nodo.getLlave().compareTo(r.getLlave())>0)
				r.setHijoDer(insertarRecursivo(nodo, r.getHijoDer()));
			if (nodo.getLlave().compareTo(r.getLlave())==0)
				throw new ExceptionNodo("El nodo esta repetido");
		}
		return r;
	}
	
	// Eliminar nodo
	
		public void deleteNodo(E llave) throws ExceptionNodo {
		// Buscar n en raiz
			raiz = deleteNodo(llave, raiz);
		}

		public NodoB<E> deleteNodo(E llave, NodoB<E> r) throws ExceptionNodo {

			if (r == null)
				throw new ExceptionNodo("El nodo no se encuentra");
			else {
				if (llave.compareTo(r.getLlave()) < 0)
					r.setHijoIzq(deleteNodo(llave, r.getHijoIzq()));
				else
					if (llave.compareTo(r.getLlave()) > 0)
						r.setHijoDer(deleteNodo(llave, r.getHijoDer()));
					else {
						// Caso 3
							if (r.getHijoDer() != null && r.getHijoIzq() != null) {
								NodoB<E> antecesor = buscarAntecesor(r);
								r.setLlave(antecesor.getLlave());
								r.setHijoIzq(deleteNodo(antecesor.getLlave(), r.getHijoIzq()));
							} else
								// Caso 2 o Caso 1
								if (r.getHijoDer() != null) {
									r = r.getHijoDer();
								} else
									r = r.getHijoIzq();
					}	
			}
			return r;
		}
		
		public NodoB<E> buscarAntecesor(NodoB<E> n) throws ExceptionNodo{
			 return (n.getHijoIzq()==null)? null:buscarMax(n.getHijoIzq());
		}
		
		public NodoB<E> buscarMax(NodoB<E> n) throws ExceptionNodo{
			 return (n.getHijoDer()==null)? n: buscarMax(n.getHijoDer());
		}
	
	/* public ABB<E> preordenArbol(ArrayList<E> arreglo) throws ExceptionNodo{
		if (arreglo == null)
			throw new ExceptionNodo("No hay parametros suficientes");
		NodoB<E> nodo = new NodoB<E>(arreglo.get(0));
		return new ABB<E>(preordenArbol(arreglo, 1, nodo));
	}
	
	private NodoB<E> preordenArbol(ArrayList<E> arreglo, int i, NodoB<E> nodo) {
		if(arreglo.size() == i)
			return nodo;
		if (nodo.getPadre() != null && arreglo.get(i).compareTo(nodo.getPadre().getLlave()) > 0)
			return null;
		else {
			if (arreglo.get(i).compareTo(nodo.getLlave()) < 0)
				nodo.setHijoIzq(preordenArbol(arreglo, i + 1, new NodoB<E>(arreglo.get(i))));
			else
				nodo.setHijoDer(preordenArbol(arreglo, i + 1, new NodoB<E>(arreglo.get(i))));
		}
		return nodo;
	} */
	
	//	Retornar Árbol recibiendo un arreglo

	public void preordenTree(ArrayList<E> arreglo)throws ExceptionNodo{
		if (arreglo == null)
			throw new ExceptionNodo("No hay parametros suficientes");
		raiz = new NodoB<E>(arreglo.get(0));
		for (int i = 0; i < arreglo.size(); i++) {
			insertar(new NodoB<E>(arreglo.get(i)));
		}
	}
	
	public void postordenTree(ArrayList<E> arreglo)throws ExceptionNodo{
		if (arreglo == null)
			throw new ExceptionNodo("No hay parametros suficientes");
		raiz = new NodoB<E>(arreglo.get(arreglo.size()-1));
		for (int i = 0; i < arreglo.size(); i++) {
			insertar(new NodoB<E>(arreglo.get(i)));
		}
	}

	public static void main(String[] args) {
		NodoB<Integer> n1 = new NodoB<Integer>(1);
		NodoB<Integer> n2 = new NodoB<Integer>(2);
		NodoB<Integer> n3 = new NodoB<Integer>(3);
		NodoB<Integer> n4 = new NodoB<Integer>(4);
		NodoB<Integer> n5 = new NodoB<Integer>(5);
		NodoB<Integer> n6 = new NodoB<Integer>(6);
		NodoB<Integer> n7 = new NodoB<Integer>(7);
		NodoB<Integer> n8 = new NodoB<Integer>(8);
		NodoB<Integer> n9 = new NodoB<Integer>(9);
		NodoB<Integer> n10 = new NodoB<Integer>(10);
		NodoB<Integer> n15 = new NodoB<Integer>(15);
		NodoB<Integer> n16 = new NodoB<Integer>(16);
		
		/*n6.setHijoIzq(n4);
		n4.setHijoIzq(n1);
		n4.setHijoDer(n5);
		n6.setHijoDer(n8);
		n8.setHijoIzq(n7);*/
		
		ABB<Integer> a = new ABB<Integer>(n5);
		
		try {
//			System.out.println(a.busqueda(4));
			a.insertar(n2);
			a.insertar(n3);
			a.insertar(n1);
			a.insertar(n9);
			a.insertar(n7);
			a.insertar(n8);
			a.insertar(n6);
			a.insertar(n4);
			a.insertar(n10);
			a.insertar(n15);
			a.insertar(n16);
			
			a.inorden();
			a.postorden();
			a.preorden();
			a.deleteNodo(2);
			
			a.preorden();
		} catch (ExceptionNodo e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		
		
		
		
	}

}
