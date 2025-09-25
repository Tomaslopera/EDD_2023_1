package Principal;

public class NodoB<E extends Comparable<E>> {
	
	protected E llave;
	protected NodoB<E> hijoIzq;
	protected NodoB<E> hijoDer;
	protected NodoB<E> padre;
	
	public NodoB(E llave) {
		this.llave = llave;
		this.hijoIzq = null;
		this.hijoDer = null;
		this.padre = null;
	}

	public NodoB(E llave, NodoB<E> hijoIzq, NodoB<E> hijoDer, NodoB<E> padre) {
		super();
		this.llave = llave;
		this.hijoIzq = hijoIzq;
		this.hijoDer = hijoDer;
		this.padre = padre;
	}

	public E getLlave() {
		return llave;
	}

	public void setLlave(E llave) {
		this.llave = llave;
	}

	public NodoB<E> getHijoIzq() {
		return hijoIzq;
	}

	public void setHijoIzq(NodoB<E> hijoIzq) {
		if (hijoIzq != null) {
			hijoIzq.setPadre(this);
		}
		this.hijoIzq = hijoIzq;
	}

	public NodoB<E> getHijoDer() {
		return hijoDer;
	}

	public void setHijoDer(NodoB<E> hijoDer) {
		if (hijoDer != null) {
			hijoDer.setPadre(this);
		}
		this.hijoDer = hijoDer;
	}

	public NodoB<E> getPadre() {
		return padre;
	}

	public void setPadre(NodoB<E> padre) {
		this.padre = padre;
	}
	
	//	Altura del Nodo
	
	public int altura() {
		int contador = 0;
		int retorno = alturaRecursiva(this, contador);
		return (padre == null)? retorno : retorno - 1;
	}
	
	public int alturaRecursiva(NodoB<E> llave, int i) {
		if (llave.getHijoIzq() != null) {
			return alturaRecursiva(llave.getHijoIzq(), i + 1);
		} 
		if (llave.getHijoDer() != null){
			return alturaRecursiva(llave.getHijoDer(), i + 1);
		} 
		return i + 1;
	}
	
	// Altura Profe
	
	public int altura1(NodoB<E> n) {
		if (n == null) return -1;
		int der = (n.getHijoDer() == null? 0 : 1 + altura1(n.getHijoDer()));
		int izq = (n.getHijoIzq() == null? 0 : 1 + altura1(n.getHijoIzq()));
		return Math.max(der, izq);
	}
	
	public int altura1() {
		return altura1(this);
	}
	
	//	Hojas
	
	public int hojas() {
		return (this.getHijoDer() == null && this.getHijoIzq() == null) ? 0 : hojas(this); 
	}

	private int hojas(NodoB<E> nodo) {
		if(nodo.getHijoIzq() == null && nodo.getHijoDer() == null)
			return 1;
		int der = (nodo.getHijoDer() == null? 0 : hojas(nodo.getHijoDer()));
		int izq = (nodo.getHijoIzq() == null? 0 : hojas(nodo.getHijoIzq()));
		return der + izq;
	}

	@Override
	public String toString() {
		return "NodoB [llave=" + llave + "]";
	}

	public int FE() {
		return altura1(this.getHijoDer()) - altura1(this.getHijoIzq());
	}
	
	

}
