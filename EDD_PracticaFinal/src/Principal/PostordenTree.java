package Principal;

import java.util.*;

public class PostordenTree {
    
    public ArrayList<Integer> fromPreordenToPostorden(Integer[] preorden) {
    	int[] retorno = new int[preorden.length];
        posordenRecursivo(preorden, 0, preorden.length - 1, retorno, 0);
        ArrayList<Integer> posorden = new ArrayList<Integer>();
        for (int i = 0; i < retorno.length; i++) {
			posorden.add(retorno[i]);
		}
		return posorden;
    }

	private void posordenRecursivo(Integer[] preorden, int inicio, int fin, int[] retorno, int i) {
		if (inicio > fin)
            return;

        if (inicio == fin) {
            retorno[i] = preorden[inicio];
            return;
        }

        int raiz = preorden[inicio];
        int indiceRaiz = inicio + 1;

        while (indiceRaiz <= fin && preorden[indiceRaiz] < raiz)
            indiceRaiz++;

        int subArbolIzquierdo = indiceRaiz - inicio - 1;
        int subArbolDerecho = fin - indiceRaiz + 1;

        posordenRecursivo(preorden, inicio + 1, inicio + subArbolIzquierdo, retorno, i);
        posordenRecursivo(preorden, inicio + subArbolIzquierdo + 1, fin, retorno, i + subArbolIzquierdo);
        retorno[i + subArbolIzquierdo + subArbolDerecho] = raiz;

	}

	public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner in = new Scanner(System.in);
        String line= in.nextLine();
        String[] preordenS=line.split(",");
        Integer[] preorden=new Integer[preordenS.length];
        for (int i=0;i<preordenS.length;i++)
            preorden[i]=Integer.parseInt(preordenS[i]);
        PostordenTree p=new PostordenTree();
        //p.preordenpostorden(preorden, 0, preorden.length);
        ArrayList<Integer> resultado=p.fromPreordenToPostorden(preorden);
        for (Integer s:resultado)
            System.out.println(s);
        in.close();
    }

}