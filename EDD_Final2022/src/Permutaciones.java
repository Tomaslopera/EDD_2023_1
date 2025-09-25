import java.util.*;

public class Permutaciones {
    int[][] permutMatriz;
    
    public void calcularCombinacion(int[] lista){
    	calcularCombinacion(0, lista.length - 1, lista);
    }

     private void calcularCombinacion(int i, int j, int[] lista) {
		// TODO Auto-generated method stub
		
	}

	/**
     * @param args
     */
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner in = new Scanner(System.in);
        String line=in.nextLine();
        String[] lineSplit=line.split(",");
        int[] l= new int[lineSplit.length];
        for (int i=0;i<lineSplit.length;i++)
            l[i]=Integer.parseInt(lineSplit[i]);    
        Permutaciones p=new Permutaciones();
        p.calcularCombinacion(l);
        for (int i=0;i<p.permutMatriz.length;i++){
			for (int j=0;j<p.permutMatriz[i].length;j++) {
				if (j!=0)
					System.out.print(",");
				System.out.print(p.permutMatriz[i][j]);
			}				
			System.out.println();
		}        

    }

}