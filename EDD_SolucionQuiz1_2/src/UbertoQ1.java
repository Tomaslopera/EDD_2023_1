/* import java.util.*;

class Persona{
    private String cc;
    private String nombre;
    private String apellido;
    
    public Persona(String cc, String nombre, String apellido) {
        super();
        this.cc = cc;
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    public String getCc() {
        return cc;
    }
    
}

class Usuario extends Persona{

    public Usuario(String cc, String nombre, String apellido) {
        super(cc, nombre, apellido);
    } 
    
}

class Viaje{
	
    private Usuario Usuario;
    private Carro carro;
    private String dirOrigen, dirDestino;
    private double km;
    
    public Viaje(Usuario Usuario, Carro carro, String dirOrigen, String dirDestino, double km) {
        super();
        this.Usuario = Usuario;
        this.carro = carro;
        this.dirOrigen = dirOrigen;
        this.dirDestino = dirDestino;
        this.km = km;
    }
    
    public Usuario getUsuario() {
        return Usuario;
    }
    
    public Carro getCarro() {
        return carro;
    }
    
}

class ViajeCompartido extends Viaje{
	
    private Usuario[] otrosUsuarios;
    
    public ViajeCompartido(Usuario Usuario, Carro carro, String dirOrigen, String dirDestino, double km,
            Usuario[] otrosUsuarios) {
        super(Usuario, carro, dirOrigen, dirDestino, km);
        this.otrosUsuarios = otrosUsuarios;
    }
    
    public Usuario[] getOtrosUsuarios() {
        return otrosUsuarios;
    }
    
    
    
}

class Carro{
    
	private String matricula, marca, modelo, color;
    
	public Carro(String matricula, String marca, String modelo, String color) {
        super();
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }
   
	public String getMatricula() {
        return matricula;
    }
}



class EViajes extends Exception{
	public EViajes(String s) {
		super(s);
	}
}

public class UbertoQ1 {
    
    private Usuario[] usuarios;
    private Carro[] carros;
    private Viaje[] viajes;
    
    public UbertoQ1() {
        super();
        usuarios=new Usuario[0];
        carros=new Carro[0];
        viajes=new Viaje[0];
    }

    public int buscarUsuario(String cedula) {
        int i=0;
        while(i<usuarios.length && !usuarios[i].getCc().equals(cedula))i++;
        return (i<usuarios.length)?i:-1;
    }    
    
    public int buscarCarro(String matricula) {
        int i=0;
        while(i<carros.length && !carros[i].getMatricula().equals(matricula))i++;
        return (i<carros.length)?i:-1;
    }
    
    public Viaje[] viajesCompartidosUsuario(String cedula) throws EViajes {
    	int i = buscarUsuario(cedula);
    	if (i == -1) throw new EViajes("El usuario no existe");

    	Viaje[] retorno = new Viaje[0];
    	
    	for (int j = 0; j < viajes.length; j++) {
			if((viajes[j] instanceof ViajeCompartido)) {
				if (usuarios[i].equals(viajes[j].getUsuario())){
					retorno = Arrays.copyOf(retorno, retorno.length + 1);
					retorno[retorno.length - 1] = viajes[j];
				} else {
					int h = 0;
					while (h < ((ViajeCompartido) viajes[j]).getOtrosUsuarios().length && 
							!(usuarios[i].equals(((ViajeCompartido) viajes[j]).getOtrosUsuarios()[h]))) h++;
					if (h < ((ViajeCompartido) viajes[j]).getOtrosUsuarios().length) {
						retorno = Arrays.copyOf(retorno, retorno.length + 1);
						retorno[retorno.length - 1] = viajes[j];
					}
				}
			}	
		}
    	
    	if (retorno.length == 0) {
    		throw new EViajes("El usuario no tiene viajes compartidos");
    	}
    	
    	return retorno;
	}
    	
    public static void main(String[] args) {
        UbertoQ1 q1=new UbertoQ1();
        Scanner in = new Scanner(System.in);
        String ccUsuario=in.nextLine();
        String line;
        q1.usuarios=new Usuario[0];
        while ((line=in.nextLine()).compareTo("")!=0) {
            String[] lineSplit=line.split(",");
            if (lineSplit[0].equals("C")) {
                q1.usuarios=Arrays.copyOf(q1.usuarios, q1.usuarios.length+1);
                q1.usuarios[q1.usuarios.length-1]=new Usuario(lineSplit[1], lineSplit[2],lineSplit[3]);
            }
            else if (lineSplit[0].equals("Carro")) {
                q1.carros=Arrays.copyOf(q1.carros, q1.carros.length+1);
                q1.carros[q1.carros.length-1]=new Carro(lineSplit[1], lineSplit[2],lineSplit[3], lineSplit[4]);
            }
            else if (lineSplit[0].equals("V") || lineSplit[0].equals("VC")) {
                q1.viajes=Arrays.copyOf(q1.viajes, q1.viajes.length+1);
                Usuario cl=q1.usuarios[q1.buscarUsuario(lineSplit[1])];
                Carro ca=q1.carros[q1.buscarCarro(lineSplit[2])];
                if (lineSplit[0].equals("VC")) {
                    int cantComp=Integer.parseInt(lineSplit[6]);
                    Usuario[] usuariosCompartidos=new Usuario[cantComp];
                    for(int i=0;i<cantComp;i++) {
                        usuariosCompartidos[i]=q1.usuarios[q1.buscarUsuario(lineSplit[7+i])];
                    }
                    q1.viajes[q1.viajes.length-1]=new ViajeCompartido(cl, ca,lineSplit[3], lineSplit[4],Double.parseDouble(lineSplit[5]),usuariosCompartidos);
                
                }else
                    q1.viajes[q1.viajes.length-1]=new Viaje(cl, ca,lineSplit[3], lineSplit[4],Double.parseDouble(lineSplit[5]));
            }
        }
        try {
            Viaje[] viajesComp=q1.viajesCompartidosUsuario(ccUsuario);
            for(Viaje v:viajesComp)
                System.out.println(v.getUsuario().getCc()+"_"+v.getCarro().getMatricula());
        } catch (EViajes e) {
            System.out.println(e.getMessage());
        }
            
        in.close();
    }
} */


import java.util.*;


class Persona{
    private String cc;
    private String nombre;
    private String apellido;
    public Persona(String cc, String nombre, String apellido) {
        super();
        this.cc = cc;
        this.nombre = nombre;
        this.apellido = apellido;
    }
    public String getCc() {
        return cc;
    }
    
}

class Usuario extends Persona{

    public Usuario(String cc, String nombre, String apellido) {
        super(cc, nombre, apellido);
    }    
}

/// Complete la clase
class Taxista extends Persona{
	
	private String licencia;
	
	public Taxista(String cc, String nombre, String apellido, String licencia) {
        super(cc, nombre, apellido);
        this.licencia = licencia;
    } 
	
}

class Viaje{
	
    private Usuario Usuario;
    private Carro carro;
    private String dirOrigen, dirDestino;
    private double km;
    
    public Viaje(Usuario Usuario, Carro carro, String dirOrigen, String dirDestino, double km) {
        super();
        this.Usuario = Usuario;
        this.carro = carro;
        this.dirOrigen = dirOrigen;
        this.dirDestino = dirDestino;
        this.km = km;
    }
    
    public Usuario getUsuario() {
        return Usuario;
    }
    
    public Carro getCarro() {
        return carro;
    }

	public double getKm() {
		return km;
	}

	public void setKm(double km) {
		this.km = km;
	}
    
    
}

class ViajeCompartido extends Viaje{
	
    private Usuario[] otrosUsuarios;
    
    public ViajeCompartido(Usuario Usuario, Carro carro, String dirOrigen, String dirDestino, double km,
            Usuario[] otrosUsuarios) {
        super(Usuario, carro, dirOrigen, dirDestino, km);
        this.otrosUsuarios = otrosUsuarios;
    }
    
}

class Carro{
	
    private String matricula, marca, modelo, color;
    private Taxista conductor;
    
    public Carro(String matricula, String marca, String modelo, String color, Taxista conductor) {
        super();
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.conductor = conductor;
    }
    
    public String getMatricula() {
        return matricula;
    }

	public Taxista getConductor() {
		return conductor;
	}

	public void setConductor(Taxista conductor) {
		this.conductor = conductor;
	}

}

public class UbertoQ1 {
    
    private Usuario[] usuarios;
    private Carro[] carros;
    private Viaje[] viajes;
    private Taxista[] conductores;
    
    public UbertoQ1() {
        super();
        usuarios = new Usuario[0];
        carros = new Carro[0];
        viajes = new Viaje[0];
        conductores = new Taxista[0];
    }

    public int buscarUsuario(String cedula) {
        int i=0;
        while(i<usuarios.length && !usuarios[i].getCc().equals(cedula))i++;
        return (i<usuarios.length)?i:-1;
    }
    public  int buscarConductor(String cedula) {
        int i=0;
        while(i<conductores.length && !conductores[i].getCc().equals(cedula))i++;
        return (i<conductores.length)?i:-1;
    }
    
    public int buscarCarro(String matricula) {
        int i=0;
        while(i<carros.length && !carros[i].getMatricula().equals(matricula))i++;
        return (i<carros.length)?i:-1;
    }
    
  /*  public Carro[] devolverCarros(String cc) { NO ERA NECESARIO
    	int i = buscarConductor(cc);
    	if (i == -1) return null;
    	Carro[] retorno = new Carro[0];
    	
    	for (int j = 0; j < carros.length; j++) {
			if (carros[j].getConductor().equals(conductores[i])) {
				retorno = Arrays.copyOf(retorno, retorno.length + 1);
				retorno[retorno.length - 1] = carros[j];
 			}
		}
    	
    	if (retorno.length == 0) {
    		return null;
    	}
    	
    	return retorno;
    } */

    ///// Completar
    public Viaje[] viajesConductor(String cc) {
    	
    	Viaje[] retorno = new Viaje[0];
    	
    	for (int i = 0; i < viajes.length; i++) {
			if (viajes[i].getCarro().getConductor().getCc().equals(cc) && viajes[i].getKm() > 10) {
				retorno = Arrays.copyOf(retorno, retorno.length + 1);
				retorno[retorno.length - 1] = viajes[i];
			}
		}
    	
    	if (retorno.length == 0) {
    		return null;
    	}
    	
    	return retorno;
    }

    public static void main(String[] args) {
        UbertoQ1 q1=new UbertoQ1();
        Scanner in = new Scanner(System.in);
        String cc=in.nextLine();
        String line;
        q1.usuarios=new Usuario[0];
        while ((line=in.nextLine()).compareTo("")!=0) {
            String[] lineSplit=line.split(",");
            if (lineSplit[0].equals("C")) {
                q1.usuarios=Arrays.copyOf(q1.usuarios, q1.usuarios.length+1);
                q1.usuarios[q1.usuarios.length-1]=new Usuario(lineSplit[1], lineSplit[2],lineSplit[3]);
            }
            if (lineSplit[0].equals("T")) {
                q1.conductores=Arrays.copyOf(q1.conductores, q1.conductores.length+1);
                q1.conductores[q1.conductores.length-1]=new Taxista(lineSplit[1], lineSplit[2],lineSplit[3],lineSplit[4]);
            }
            else if (lineSplit[0].equals("Carro")) {
                q1.carros=Arrays.copyOf(q1.carros, q1.carros.length+1);
                Taxista t=q1.conductores[q1.buscarConductor(lineSplit[5])];
                q1.carros[q1.carros.length-1]=new Carro(lineSplit[1], lineSplit[2],lineSplit[3], lineSplit[4],t);
            }
            else if (lineSplit[0].equals("V") || lineSplit[0].equals("VC")) {
                q1.viajes=Arrays.copyOf(q1.viajes, q1.viajes.length+1);
                Usuario cl=q1.usuarios[q1.buscarUsuario(lineSplit[1])];
                Carro ca=q1.carros[q1.buscarCarro(lineSplit[2])];
                if (lineSplit[0].equals("VC")) {
                    int cantComp=Integer.parseInt(lineSplit[6]);
                    Usuario[] usuariosCompartidos=new Usuario[cantComp];
                    for(int i=0;i<cantComp;i++) {
                        usuariosCompartidos[i]=q1.usuarios[q1.buscarUsuario(lineSplit[7+i])];
                    }
                    q1.viajes[q1.viajes.length-1]=new ViajeCompartido(cl, ca,lineSplit[3], lineSplit[4],Double.parseDouble(lineSplit[5]),usuariosCompartidos);
                
                }else
                    q1.viajes[q1.viajes.length-1]=new Viaje(cl, ca,lineSplit[3], lineSplit[4],Double.parseDouble(lineSplit[5]));
            }
        }
        
        Viaje[] viajesT = q1.viajesConductor(cc);
        if(viajesT!=null)
            for(Viaje v:viajesT)
                System.out.println(v.getUsuario().getCc()+"_"+v.getCarro().getMatricula());
        in.close();
    }
}