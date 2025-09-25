package Principal;

import java.util.ArrayList;

public class AVL<E extends Comparable<E>>  extends ABB<E> {
	
	public AVL(NodoB<E> raiz) {
		super(raiz);
	}
	
	public void insertNodo(NodoB<E> n) throws ExceptionNodo{
		super.insertar(n);
		balancear(n);
	}

	 private void balancear(NodoB<E> n) {
		
		NodoB<E> desb = desbalance(n);
		if (desb != null) {
			NodoB<E> p = desb.getPadre();
			if (desb.FE() > 0) {
				if(desb.getHijoDer().FE() >= 0)
					desb = balanceSimpleIzq(desb); 
				else
					desb = balanceDobleIzq(desb);
			} else 
				if (desb.FE() < 0) {
				
					if (desb.getHijoIzq().FE() <= 0)
						desb = balanceSimpleDer(desb);
					else
						desb = balanceDobleDer(desb);
			}
			
			if (p == null)
				raiz = desb;
			else
				if (desb.getLlave().compareTo(p.getLlave()) > 0)
					p.setHijoDer(desb);
				else
					p.setHijoIzq(desb);
		
		}
		
	} 

	public NodoB<E> balanceDobleDer(NodoB<E> desb) {
		desb.setHijoIzq(balanceSimpleIzq(desb.getHijoIzq()));
		return balanceSimpleDer(desb);
	}

	public NodoB<E> balanceSimpleDer(NodoB<E> desb) {
		 NodoB<E> izq = desb.getHijoIzq();
		 izq.setPadre(desb.getPadre());
		 desb.setHijoIzq(izq.getHijoDer());
		 izq.setHijoDer(desb);
		 return izq;
	}

	public NodoB<E> balanceDobleIzq(NodoB<E> desb) {
		desb.setHijoDer(balanceSimpleDer(desb.getHijoDer()));
		return balanceSimpleIzq(desb);
	}

	public NodoB<E> balanceSimpleIzq(NodoB<E> desb) {
		NodoB<E> der = desb.getHijoDer();
	    der.setPadre(desb.getPadre());
	    desb.setHijoDer(der.getHijoIzq());
	    der.setHijoIzq(desb);
	    return der;
	}

	public NodoB<E> desbalance(NodoB<E> nodo) {
		NodoB<E> retorno = nodo;
		while(retorno != null && Math.abs(retorno.FE()) <= 1)
			retorno = retorno.getPadre();
		return retorno;
	} 
	
	// Eliminar
	
	public void deleteNodo1(E llave) throws ExceptionNodo {
		NodoB<E> n = super.busqueda(llave);
		NodoB<E> padre;
		if (n.getHijoDer()!=null && n.getHijoIzq()!=null)
			padre=buscarAntecesor(n).getPadre();
		else
			padre=n.getPadre();
		super.deleteNodo(llave);
		if (padre==null)
			balancear(raiz);
		else
			while (padre!=null) {
				balancear(padre);
				padre=padre.getPadre();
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
		NodoB<Integer> n12 = new NodoB<Integer>(12);
		NodoB<Integer> n13 = new NodoB<Integer>(13);
		
		AVL<Integer> a = new AVL<Integer>(n8);
		
		try {
			a.insertNodo(n3);
			a.insertNodo(n1);
			a.insertNodo(n12);
			a.insertNodo(n2);
			a.insertNodo(n9);
			a.insertNodo(n6);
			a.insertNodo(n13);
			a.insertNodo(n10);
			a.insertNodo(n5);
			a.insertNodo(n7);
			a.insertNodo(n4);
			
		} catch (ExceptionNodo e) {
			// TODO Auto-generated catch block
			System.out.println(e.getMessage());
		}
		
			a.preorden(); System.out.println();
			a.inorden(); System.out.println();
			a.postorden(); System.out.println();
			
			try {
				a.deleteNodo(3);
			} catch (ExceptionNodo e) {
				// TODO Auto-generated catch block
				System.out.println(e.getMessage());
			}
			
			System.out.println();
			
			a.preorden(); System.out.println();
			a.inorden(); System.out.println();
			a.postorden(); System.out.println();
		
	}

}
