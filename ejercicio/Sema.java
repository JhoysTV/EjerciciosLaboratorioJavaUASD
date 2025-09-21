//Jhoys A. Alcantara v. 100276330

interface Semaforo{
	void cambiarColor();
	void desplegarEstado();
}

class SEBA implements Semaforo{
	private String estado;
	
	public SEBA(){
		estado = "Rojo";
	}
	public String getEstado(){
		return estado;
	}
	
	public void cambiarColor(){

		if (estado.equals("Rojo")){
			estado = "Verde";
		}else if(estado.equals("Verde")){
			estado = "Amarrillo";
		}else if (estado.equals("Amarrillo")){
			estado = "Rojo";
		}
	}

	public void desplegarEstado(){
		System.out.println ("Tipo Producto: SEBA");
		System.out.println("El Semaforo esta en :"+ estado);
	}

}

class SEES implements Semaforo{
	
	private String estado;
	int contador = 0;

	public SEES(){
	estado = "Rojo";
	}

	public String getEstado(){
		return estado;
	}
	
	public void cambiarColor(){
		
		if (estado.equals("Rojo")){
			estado = "Verde";
			contador += 1;
		}else if(estado.equals("Verde")){
			estado = "Amarrillo";
			contador += 1;
		}else if (estado.equals("Amarrillo")){
			estado = "Rojo";
			contador += 1;
                  }else if (estado.equals("Rojo")){
			estado = "Verde";
			contador += 1;

                  }else if(estado.equals("Verde")){
			estado = "Amarrillo";
                        contador += 1;

                   }else if (estado.equals("Rojo")){
			estado = "Verde";
			contador += 1;
		}
	}

	public void desplegarEstado(){
		System.out.println("Tipos Producto: SEES");
		System.out.println("El Semaforo esta en :"+ estado);
		System.out.println("Las Veces que Cambio fueron:"+ contador);
	}
}

class SEAV implements Semaforo{
	
	private String estado;
	int contadorVerde = 0;
	int contadorAmarrillo = 0;
	int contadorRojo = 0;

	public SEAV(){
	estado = "Rojo";
	}

	public String getEstado(){
		return estado;
	}
	
	public void cambiarColor(){
		
		if (estado.equals("Rojo")){
			estado = "Verde";
			contadorVerde += 1;
		}else if(estado.equals("Verde")){
			estado = "Amarrillo";
			contadorAmarrillo += 1;
		}else if (estado.equals("Amarrillo")){
			estado = "Rojo";
			contadorRojo += 1;
		}
	}

	public void desplegarEstado(){
		System.out.println("Tipos Producto: SEAV");
		System.out.println("El Semaforo esta en :"+ estado);
		System.out.println("Las Veces que Cambio a Verde Fueron:"+ contadorVerde);
		System.out.println("Las Veces que Cambio a Amarrillo fueron:"+ contadorAmarrillo);
		System.out.println("Las Veces que Cambio a Rojo fueron:"+ contadorRojo);
	}
}

public class Sema{
	public static void main(String args[]){

		Semaforo objSema ;
		if(args[0].equals("SEBA")){
		objSema = new SEBA();
		objSema.cambiarColor();
		objSema.cambiarColor();
		objSema.cambiarColor();
		
		objSema.desplegarEstado();

		}
		else if(args[0].equals("SEES"))
		{
		 objSema = new SEES();
		 
		 objSema.cambiarColor();
		 objSema.cambiarColor();
		 objSema.cambiarColor();
		 
		 objSema.desplegarEstado();	
		}
		else if (args[0].equals("SEAV"))
		{
		objSema = new SEAV();
		
		objSema.cambiarColor();
		objSema.cambiarColor();
		objSema.cambiarColor();
		
		objSema.desplegarEstado();	
		}		
	}
}