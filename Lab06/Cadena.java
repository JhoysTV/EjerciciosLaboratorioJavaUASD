/*  Jhoys A. Alcantara V.
	Matricula: 100276330.
	Programacion II (Java).
	Laboratorio No. 06. 
*/

public class Cadena{
	
public static void main(String args[]){

		try{

			if(!"NO-ACTION".equals(args[0])){

			System.out.println("Cantidad de Caracteres: "+args[0].length());	
			System.out.println("Conversion a Mayuscula: "+args[0].toUpperCase());
			System.out.println("Conversion a Minuscula: "+args[0].toLowerCase());

			}
		}
		catch (Exception ex){
			System.out.println("Ha Ocurrido Una Exception: "+ex);
		}
	}

}