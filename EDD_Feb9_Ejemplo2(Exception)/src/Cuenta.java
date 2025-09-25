
public class Cuenta {
	
	private float saldo;
	
	public Cuenta(float saldoinicial) {
		saldo = saldoinicial;
	}
	
	/* Método que deposita un valor
    comprueba que el valor a depositar es positivo.
	Si no lo es eleva una excepción de tipo EValorNegativo */
	
	public void depositar(float v) throws EValorNegativo{
		if (v > 0) 
			saldo += v;
		 else 
			throw new EValorNegativo("El saldo debe ser mayor a cero");
		
	}
	
	/* método para extraer, recibe el valor que se quiere
	extraer, si es negativo eleva la excepción y si es mayor que el saldo de la cuenta también eleva una excepción
	*/
	
	public void extraer(float v) throws EValorNegativo, EValorMayorSaldo{
		if (v>0)
			if(v <= saldo)
				saldo -= v;
			else
				throw new EValorMayorSaldo();
		else
			throw new EValorNegativo("El saldo a extraer debe ser mayor que cero");
	}
	
	public float getSaldo() {
		return saldo;
	}
	
}
