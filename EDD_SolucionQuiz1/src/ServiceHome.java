//import java.util.Arrays;
//import java.util.Scanner;
//
//
//abstract class Servicio{
//    private double precio;
//    private String codigo;
//    private double descuento;
//    
//    public Servicio(double precio,double descuento, String codigo) {
//        super();
//        this.precio = precio;
//        this.codigo = codigo;
//        this.descuento=descuento;
//    }
//    
//    public String getCodigo() {
//        return codigo;
//    }
//    public void setCodigo(String codigo) {
//        this.codigo = codigo;
//    }
//    
//    public double calcularPrecioDescuento(){ // LO HICE MALO
////        if (descuento > 0)
//            return precio = precio - (precio/100)*descuento;
////        else 
////            return precio;
//    }
//
///*	public double getPrecio() {
//		return precio;
//	}
//
//	public void setPrecio(double precio) {
//		this.precio = precio;
//	}
//
//	public double getDescuento() {
//		return descuento;
//	}
//
//	public void setDescuento(double descuento) {
//		this.descuento = descuento;
//	}
//   */ 
//}
//
//
//class TV extends Servicio{
//    private String tipo;
//
//    public TV(double precio,double descuento, String codigo, String tipo) {
//        super(precio, descuento, codigo);
//        this.tipo = tipo;
//    }
///*
//	public String getTipo() {
//		return tipo;
//	}
//
//	public void setTipo(String tipo) {
//		this.tipo = tipo;
//	}
//    */
//}
//
//
//class Internet extends Servicio{
//    private int anchoB;
//
//    public Internet(double precio,double descuento, String codigo, int anchoB) {
//        super(precio, descuento, codigo);
//        this.anchoB = anchoB;
//    }
//
//	public int getAnchoB() {
//		return anchoB;
//	}
//
//	public void setAnchoB(int anchoB) {
//		this.anchoB = anchoB;
//	}
//    
//}
//
//
//class Telefono extends Servicio{
//    private String tipo;
//    private int minutos;
//    
//    public Telefono(double precio,double descuento, String codigo, String tipo, int minutos) {
//        super(precio, descuento, codigo);
//        this.tipo = tipo;
//        this.minutos = minutos;
//    }
///*
//	public String getTipo() {
//		return tipo;
//	}
//
//	public void setTipo(String tipo) {
//		this.tipo = tipo;
//	}
//
//	public int getMinutos() {
//		return minutos;
//	}
//
//	public void setMinutos(int minutos) {
//		this.minutos = minutos;
//	}
//    */
//}
//
//class ENoCombo extends Exception {
//    
//    public ENoCombo(String s) {
//        super(s);
//    }
//    
//}
//
//
//class Combo extends Servicio{
//    Servicio[] listaServicios;
//
//    public Combo(double precio, double descuento, String codigo, Servicio[] listaServicios) {
//        super(precio, descuento, codigo);
//        this.listaServicios = listaServicios;
//    }
///*
//	public Servicio[] getListaServicios() {
//		return listaServicios;
//	}
//
//	public void setListaServicios(Servicio[] listaServicios) {
//		this.listaServicios = listaServicios;
//	}
//    */
//}
//
//
//public class ServiceHome {
//    
//    private Servicio[] listaServicios;
//    
//    public int buscarServicio(String codigo) {
//		int i=0;
//        while(i<listaServicios.length && !listaServicios[i].getCodigo().equals(codigo))i++;
//		return (i<listaServicios.length)?i:-1;
//	}
//
//    public String[] listaCodigosCombosPrecioMenor(double limiteprecio) throws ENoCombo {
//        String[] retorno = new String[0];
////        boolean flag = true;
//        
//        for (int i = 0; i < listaServicios.length; i++) {
//            if (listaServicios[i].calcularPrecioDescuento() < limiteprecio && listaServicios[i] instanceof Combo) {
//                retorno = Arrays.copyOf(retorno, retorno.length + 1);
//                retorno[retorno.length - 1] = listaServicios[i].getCodigo();
////                flag = false;
//            }
//        }
//        
//        if (/*flag*/retorno.length == 0) {
//            throw new ENoCombo("No hay combos con precio menor que " + limiteprecio);
//        } else 
//        
//        return retorno;
//    }
//    
//    public static void main(String[] args) {
//        ServiceHome q1=new ServiceHome();
//        Scanner in = new Scanner(System.in);        
//        double limiteprecio=Double.parseDouble(in.nextLine());
//        String line;
//        q1.listaServicios=new Servicio[0];
//        while ((line=in.nextLine()).compareTo("")!=0) {
//            String[] lineSplit=line.split(" ");
//            if (lineSplit[1].equals("TV")) {
//                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
//                q1.listaServicios[q1.listaServicios.length-1]=new TV(Double.parseDouble(lineSplit[3]), Double.parseDouble(lineSplit[4]), lineSplit[0], lineSplit[2]);
//            }
//                
//            else if(lineSplit[1].equals("Internet")) {
//                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
//                q1.listaServicios[q1.listaServicios.length-1]=new Internet(Double.parseDouble(lineSplit[3]), Double.parseDouble(lineSplit[4]), lineSplit[0], Integer.parseInt(lineSplit[2]));
//            }    
//            else if (lineSplit[1].equals("Telefono")) {
//                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
//                q1.listaServicios[q1.listaServicios.length-1]=new Telefono(Double.parseDouble(lineSplit[3]), Double.parseDouble(lineSplit[4]), lineSplit[0], lineSplit[2], Integer.parseInt(lineSplit[5]));
//            }else {
//                Servicio[] listaS=new Servicio[lineSplit.length-3];
//                for(int i=0;i<listaS.length;i++) {
//                    int cod=q1.buscarServicio(lineSplit[i+3]);
//                    if(cod!=-1)
//                        listaS[i]=q1.listaServicios[cod];
//                }
//                    
//                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
//                q1.listaServicios[q1.listaServicios.length-1]=new Combo(Double.parseDouble(lineSplit[1]), Double.parseDouble(lineSplit[2]), lineSplit[0], listaS);
//            }
//                
//        }
//        
//		try {
//			 String[] codigos;
//			codigos = q1.listaCodigosCombosPrecioMenor(limiteprecio);
//			for(String c:codigos)
//	            System.out.println(c);
//		} catch (ENoCombo e) {
//			// TODO Auto-generated catch block
//			System.out.println(e.getMessage());
//		}    
//
//    }
//
//}