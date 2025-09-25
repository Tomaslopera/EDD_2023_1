import java.util.*;

abstract class Servicio{
    private double precio;
    private String codigo;
    private double descuento;
    
    public Servicio(double precio,double descuento, String codigo) {
        super();
        this.precio = precio;
        this.codigo = codigo;
        this.descuento=descuento;
    }  
    
    public String getCodigo() {
        return codigo;
    }
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }  
    // Crear getCodigo
}


class TV extends Servicio{
    private String tipo;

    public TV(double precio,double descuento, String codigo, String tipo) {
        super(precio, descuento, codigo);
        this.tipo = tipo;
    }
    
}


class Internet extends Servicio{
    private int anchoB;

    public Internet(double precio,double descuento, String codigo, int anchoB) {
        super(precio, descuento, codigo);
        this.anchoB = anchoB;
    }
    
}


class Telefono extends Servicio{
    private String tipo;
    private int minutos;
    public Telefono(double precio,double descuento, String codigo, String tipo, int minutos) {
        super(precio, descuento, codigo);
        this.tipo = tipo;
        this.minutos = minutos;
    }
    
}
class Combo extends Servicio{
    Servicio[] listaServicios;

    public Combo(double precio, double descuento, String codigo, Servicio[] listaServicios) {
        super(precio, descuento, codigo);
        this.listaServicios = listaServicios;
    }
    
    public boolean isInternet() {
    	int i = 0;
    	while(i < listaServicios.length && !(listaServicios[i] instanceof Internet)) i++;
    	return (i < listaServicios.length);
    }
    
}


// Completar la clase Cliente
class Cliente{
	
	private String cc;
    private String nombre;
    private Servicio[] servicios;
    
    public Cliente(String cc, String nombre) {
        this.cc = cc;
        this.nombre = nombre;
        servicios = new Servicio[0];
    }

    public String getNombre() {
		return nombre;
	}

	// adicionar servicio
    public void addServicio(Servicio servicio) {
    	servicios = Arrays.copyOf(servicios, servicios.length + 1);
        servicios[servicios.length - 1] = servicio;
    }    

    // si tiene servicio de internet
    public boolean isServiceInternet() { // NO LO HICE
    	int i = 0;
    	while(i < servicios.length && !(servicios[i] instanceof Internet) && 
    			!(servicios[i] instanceof  Combo && ((Combo)servicios[i]).isInternet())) i++;
    	return (i < servicios.length);
    }
}


class ECliente extends Exception{
    
    public ECliente(String s) {
        super(s);
    }
    
}


public class Solucion {
    Servicio[] listaServicios;
    Cliente[] clientes;
    
    public Solucion() {
        listaServicios=new Servicio[0];
        clientes=new Cliente[0];
    }

    public int buscarServicio(String codigo) {
        int i=0;
        while(i<listaServicios.length && !listaServicios[i].getCodigo().equals(codigo))i++;
        return (i<listaServicios.length)?i:-1;
    }
    //// Completar 
    public Cliente[] clientesConInternet() throws ECliente {
    	Cliente[] retorno = new Cliente[0];
    	
    	for (Cliente c : clientes) {
			if(c.isServiceInternet()) {
				retorno = Arrays.copyOf(retorno, retorno.length + 1);
                retorno[retorno.length - 1] = c;
			}
		}
    	
    	if (retorno.length == 0) {
            throw new ECliente("No hay clientes con internet");
        }
        
        return retorno;
    }
    
    public static void main(String[] args) {
        Solucion q1=new Solucion();
        Scanner in = new Scanner(System.in);        
        double limiteprecio=Double.parseDouble(in.nextLine());
        String line;
        q1.listaServicios=new Servicio[0];
        while ((line=in.nextLine()).compareTo("")!=0) {
            String[] lineSplit=line.split(",");
            
            if (lineSplit[0].equals("U")) {
                q1.clientes=Arrays.copyOf(q1.clientes, q1.clientes.length+1);
                q1.clientes[q1.clientes.length-1]=new Cliente(lineSplit[1], lineSplit[2]);
                Servicio[] listaS=new Servicio[lineSplit.length-3];
                for(int i=0;i<listaS.length;i++) {
                    int cod=q1.buscarServicio(lineSplit[i+3]);
                    if(cod!=-1)
                        q1.clientes[q1.clientes.length-1].addServicio(q1.listaServicios[cod]);
                }
            }
            else if (lineSplit[1].equals("TV")) {
                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
                q1.listaServicios[q1.listaServicios.length-1]=new TV(Double.parseDouble(lineSplit[3]), Double.parseDouble(lineSplit[4]), lineSplit[0], lineSplit[2]);
            }
                
            else if(lineSplit[1].equals("Internet")) {
                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
                q1.listaServicios[q1.listaServicios.length-1]=new Internet(Double.parseDouble(lineSplit[3]), Double.parseDouble(lineSplit[4]), lineSplit[0], Integer.parseInt(lineSplit[2]));
            }    
            else if (lineSplit[1].equals("Telefono")) {
                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
                q1.listaServicios[q1.listaServicios.length-1]=new Telefono(Double.parseDouble(lineSplit[3]), Double.parseDouble(lineSplit[4]), lineSplit[0], lineSplit[2], Integer.parseInt(lineSplit[5]));
            }else {
                Servicio[] listaS=new Servicio[lineSplit.length-3];
                for(int i=0;i<listaS.length;i++) {
                    int cod=q1.buscarServicio(lineSplit[i+3]);
                    if(cod!=-1)
                        listaS[i]=q1.listaServicios[cod];
                }
                    
                q1.listaServicios=Arrays.copyOf(q1.listaServicios, q1.listaServicios.length+1);
                q1.listaServicios[q1.listaServicios.length-1]=new Combo(Double.parseDouble(lineSplit[1]), Double.parseDouble(lineSplit[2]), lineSplit[0], listaS);
            }
                
        }
        
        try {
			for(Cliente c: q1.clientesConInternet())
			    System.out.println(c.getNombre());
		} catch (ECliente e) {
			
			System.out.println(e.getMessage());
		}
        
            
    }

}