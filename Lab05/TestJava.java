import java.util.*;
interface Semaforo {
void cambiarColor();
void desplegarEstado();
}

class SEBA implements Semaforo{
	
private String color="";
private String tipo="SEBA";

public SEBA(String p_color){
	color=p_color;
}
public String getColor()
{
	return color;
}
public void cambiarColor(){
if(color=="VERDE"||color=="verde")
	color="AMARILLO";
	if(color=="AMARILLO"||color=="Amarillo")
		color="ROJO";
		if(color=="ROJO"||color=="Rojo")
			color="VERDE";
}
public void desplegarEstado(){
	System.out.println("Tipo: "+tipo);
	System.out.println("Color Del Semaforo: "+color);
	
}
}

class SEES implements Semaforo{
	
private String color="";
private String tipo="SEES";
private int numVeces=3;

public SEES(String p_color){
color = p_color;
}	

public void cambiarColor(){

}
public void desplegarEstado(){
System.out.println("Tipo: "+tipo);
System.out.println("Color Del Semaforo: "+color);
System.out.println("Veces Que Cambiado: "+ numVeces);
}

}

class SEAV implements Semaforo{
	
private String color="";
private String tipo="SEAV";
private int numVeces=3;

public SEAV(){
}

public void cambiarColor(){

}
public void desplegarEstado(){
	System.out.println("Tipo: "+tipo);
System.out.println("Color Del Semaforo: "+color);
System.out.println("Veces Que Cambiado: "+ numVeces);
}

}

public class TestJava
   {
   	  public static void main(String[] args)
   	   {
SEBA objSeba = new SEBA("ROJO");
SEBA objSeba1 = new SEBA("AMARILLO");
SEBA objSeba2 = new SEBA("VERDE");  
SEBA [] unSemaforo = new SEBA[3] ;

unSemaforo[0]=objSeba;
unSemaforo[1]=objSeba1;
unSemaforo[2]=objSeba2;

for(int i =0;i<unSemaforo.length ; i++)
{
unSemaforo[i].desplegarEstado();
unSemaforo[i].cambiarColor();

}	

SEES objSEES = new SEES("ROJO");
SEES objSEES1 = new SEES("AMARILLO");
SEES objSEES2 = new SEES("VERDE");  
SEES [] unSemaforo1 = new SEES[3] ;

unSemaforo1[0]=objSEES;
unSemaforo1[1]=objSEES1;
unSemaforo1[2]=objSEES2;
for(int i =0;i<unSemaforo1.length ; i++)
{
unSemaforo1[i].desplegarEstado();
}	
/*
SEAV objSEAV = new SEAV("VERDE");
SEAV objSEAV1 = new SEAV("AMARILLO");
SEAV objSEAV2 = new SEAV("ROJO");  
SEAV [] unSemaforo2 = new SEAV[3] ;

unSemaforo1[0]=objSEAV;
unSemaforo1[1]=objSEAV1;
unSemaforo1[2]=objSEAV2;
for(int i =0;i<unSemaforo2.length ; i++)
{
unSemaforo2[i].desplegarEstado();
}	*/
   	   }

    } 