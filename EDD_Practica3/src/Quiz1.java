//import java.util.*;
//
//// Complete todo lo que necesiten estas clases
//class PaqueteReciclaje{
//	
//    private String barrio;
//    private double kg;
//    private boolean aceptable;
//    private double kgmalos; // kg que clasificaron mal o no tienen buen estado
//    
//    public PaqueteReciclaje(String barrio, double kg, boolean aceptable, double kgmalos) {
//        super();
//        this.barrio = barrio;
//        this.kg = kg;
//        this.aceptable = aceptable;
//        this.kgmalos = kgmalos;
//    }
//    
//    public double getKgBuenos() {
//    	return kg - kgmalos;
//    }
//
//	public String getBarrio() {
//		return barrio;
//	}
//
//	public void setBarrio(String barrio) {
//		this.barrio = barrio;
//	}
//
//	public double getKg() {
//		return kg;
//	}
//
//	public void setKg(double kg) {
//		this.kg = kg;
//	}
//
//	public boolean isAceptable() {
//		return aceptable;
//	}
//
//	public void setAceptable(boolean aceptable) {
//		this.aceptable = aceptable;
//	}
//
//	public double getKgmalos() {
//		return kgmalos;
//	}
//
//	public void setKgmalos(double kgmalos) {
//		this.kgmalos = kgmalos;
//	}
//    
//}
//
// class ENoDisponible extends Exception {
//	
//	public ENoDisponible(String s) {
//		super(s);
//	}
//
//}
//
//class PaqueteVidrio extends PaqueteReciclaje {
//	
//	private double kgIncoloro;
//	private double kgVerde;
//	private double kgAmbar;
//	
//	PaqueteVidrio(String barrio, double kg, boolean aceptable, double kgmalos, double kgIncoloro, double kgVerde, double kgAmbar){
//		super(barrio, kg, aceptable, kgmalos);
//		this.kgIncoloro = kgIncoloro;
//		this.kgVerde = kgVerde;
//		this.kgAmbar = kgAmbar;
//	}
//
//	public double getKgIncoloro() {
//		return kgIncoloro;
//	}
//
//	public void setKgIncoloro(double kgIncoloro) {
//		this.kgIncoloro = kgIncoloro;
//	}
//
//	public double getKgVerde() {
//		return kgVerde;
//	}
//
//	public void setKgVerde(double kgVerde) {
//		this.kgVerde = kgVerde;
//	}
//
//	public double getKgAmbar() {
//		return kgAmbar;
//	}
//
//	public void setKgAmbar(double kgAmbar) {
//		this.kgAmbar = kgAmbar;
//	}
//	
//}
//
//class PaquetePlastico extends PaqueteReciclaje {
//    
//	private double kgDuro, kgBlando;
//
//	public PaquetePlastico(String barrio, double kg, boolean aceptable, double kgmalos, double kgDuro, double kgBlando) {
//		super(barrio, kg, aceptable, kgmalos);
//		this.kgDuro = kgDuro;
//		this.kgBlando = kgBlando;
//	}
//
//	public double getKgDuro() {
//		return kgDuro;
//	}
//
//	public void setKgDuro(double kgDuro) {
//		this.kgDuro = kgDuro;
//	}
//
//	public double getKgBlando() {
//		return kgBlando;
//	}
//
//	public void setKgBlando(double kgBlando) {
//		this.kgBlando = kgBlando;
//	}
//	
//	
//	
//}
//
//class PaqueteCarton extends PaqueteReciclaje {
//
//	public PaqueteCarton(String barrio, double kg, boolean aceptable, double kgmalos) {
//		super(barrio, kg, aceptable, kgmalos);
//	}
//    
//	
//	
//}
//
//class UnidadReciclaje{
//	
//    private PaqueteReciclaje[] paquetes;
//    
//    
//    public UnidadReciclaje(PaqueteReciclaje[] paquetes) {
//        this.paquetes = paquetes;
//    }
//
//    // buscarPaquetes de vidrio de un barrio determinado y devolver el total de kgAmbar, kgVerde, kgIncoloro, en ese orden
//    public double [] buscarPaqueteVidrio(String barrio) throws ENoDisponible {
//        double[] retorno = new double[3];
//        
//        boolean flag = true;
//        int i;
//        for(i = 0; i < paquetes.length ; i++) {
//        	if (paquetes[i].getBarrio().compareTo(barrio) == 0 && paquetes[i] instanceof PaqueteVidrio) {
//        		PaqueteVidrio pv = (PaqueteVidrio) paquetes[i];
//                retorno[0] += pv.getKgAmbar();
//                retorno[1] += pv.getKgVerde();
//                retorno[2] += pv.getKgIncoloro();
//                flag = false;
//        	}
//        }
//        
//        if (flag) {
//        	throw new ENoDisponible("El barrio no ha reciclado vidrio");
//        }
//    	
//    	return retorno;           
//    }
//    
//    // Lista barrios sin repetir en el orden de aparicion que estan en la lista de paquetes
//    public String[] barriosConPaquetes() {
//    	String[] retorno = new String[0];
//    	
//    	for (PaqueteReciclaje p : paquetes) {
//    		String barrio = p.getBarrio();
//    		int i = -1;
//    		while(++i < retorno.length && retorno[i].compareToIgnoreCase(barrio) != 0);
//    		if (i == retorno.length) {
//    			retorno = Arrays.copyOf(retorno, retorno.length + 1);
//    			retorno[retorno.length - 1] = barrio;
//    		}
//    	}
//    	
//        return retorno;
//    }
//    
//    
//    // Lista de kg buenos para cada uno de los barrios
//    public double[] kgPorBarrios() {
//    	String[] barrios = barriosConPaquetes();
//    	double[] retorno = new double[barrios.length];
//    	
//    	for (PaqueteReciclaje p : paquetes) {
//    		String barrio = p.getBarrio();
//    		int j = -1;
//    		while(++j < paquetes.length && barrios[j].compareToIgnoreCase(barrio) != 0);
//    		retorno[j] += p.getKgBuenos();
//		}
//    	
//        return retorno;
//    }
//    
//    public double[] kgPlasticoDuro() {
//    	String[] barrios = barriosConPaquetes();
//    	double[] retorno = new double[barrios.length];
//    	
//    	for (PaqueteReciclaje p : paquetes) {
//    		if (p != null) {
//    			String barrio = p.getBarrio();
//        		int j = -1;
//        		while(++j < paquetes.length && barrios[j].compareToIgnoreCase(barrio) != 0);
//        		if (p instanceof PaquetePlastico) {
//        			PaquetePlastico pp = (PaquetePlastico) p;
//            		retorno[j] += pp.getKgDuro();
//        		}
//    		}
//		}
//    	
//        return retorno;
//    }
//    
//}
//
//public class Quiz1 {
//
//}
//
//    public static void main(String[] args) throws ENoDisponible {
//		Scanner in = new Scanner(System.in);		
//		String ejercicio = in.nextLine();
//		String barrio = null;
//		if (ejercicio.equals("0"))
//			barrio = in.nextLine();
//		String line;
//		Quiz1[] paquetes = new Quiz1[0];
//		
//		while ((line = in.nextLine()).compareTo("") != 0) {
//			String[] lineSplit = line.split(" ");
//			paquetes = Arrays.copyOf(paquetes, paquetes.length+1);
//			//PaqueteVidrio(String barrio, double kg, boolean aceptable, double kgmalos, double kgIncoloro, double kgVerde, double kgAmbar)			
//			if (lineSplit[0].equals("V"))
//				paquetes[paquetes.length-1] = new PaqueteVidrio(lineSplit[1], Float.parseFloat(lineSplit[2]), 
//						 Boolean.parseBoolean(lineSplit[3]), Float.parseFloat(lineSplit[4]), Float.parseFloat(lineSplit[5]), Float.parseFloat(lineSplit[6]), Float.parseFloat(lineSplit[7]));
//			
//			//PaquetePlastico(String barrio, double kg, boolean aceptable, double kgmalos, double kgDuro, double kgBlando)
//			if (lineSplit[0].equals("P"))
//				paquetes[paquetes.length-1]=new PaquetePlastico(lineSplit[1], Float.parseFloat(lineSplit[2]), 
//						Boolean.parseBoolean(lineSplit[3]), Float.parseFloat(lineSplit[4]), Float.parseFloat(lineSplit[5]), Float.parseFloat(lineSplit[6]));
//			if (lineSplit[0].equals("C"))
//				paquetes[paquetes.length-1]=new PaqueteCarton(lineSplit[1], Float.parseFloat(lineSplit[2]), 
//						Boolean.parseBoolean(lineSplit[3]), Float.parseFloat(lineSplit[4]));
//			
//		}
//		
//		UnidadReciclaje u = new UnidadReciclaje(paquetes);
//		
//		if (ejercicio.equals("0")) {
//			try {
//				double [] pvidrio = u.buscarPaqueteVidrio(barrio);
//				for (int i=0;i < pvidrio.length;i++) {
//					if (i!=0)
//						System.out.print(", ");
//						System.out.print(pvidrio[i]);			
//				}
//				System.out.println();
//			} catch (Exception e) {
//				System.out.println(e.getMessage());
//			}
//		}else if (ejercicio.equals("1.0")) {
//			//Barrios
//			String[] barrios=u.barriosConPaquetes();
//			System.out.print("Barrios: ");
//			for (int i=0;i<barrios.length;i++) {
//				if (i!=0)
//					System.out.print(", ");
//				System.out.print(barrios[i]);			
//			}
//			System.out.println();
//		}
//		else if (ejercicio.equals("1.1")) {
//			//Barrios y kgs totales
//			String[] barrios=u.barriosConPaquetes();
//			double[] kgsBarrios= u.kgPorBarrios();
//			System.out.print("Barrios: ");
//			for (int i=0;i<barrios.length;i++) {
//				if (i!=0)
//					System.out.print(", ");
//				System.out.print(barrios[i]+"-"+kgsBarrios[i]);			
//			}
//			System.out.println();
//		}else if (ejercicio.equals("1.2")) {
//			//Barrios y kgs de plastico duro
//			String[] barrios=u.barriosConPaquetes();
//			double[] kgsBarrios= u.kgPlasticoDuro();
//			System.out.print("Barrios: ");
//			for (int i=0;i<barrios.length;i++) {
//				if (i!=0)
//					System.out.print(", ");
//				System.out.print(barrios[i]+"-"+kgsBarrios[i]);			
//			}
//			System.out.println();
//		}
//		
//		in.close();
//    }
//}