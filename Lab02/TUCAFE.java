// Programcion II (JAVA) practica No.2 Maquina de Cafe
// Jhoys A. Alcantara V. - 100276330

import java.util.Scanner;
import  java.io.*; 

class MaquinaCafetera{
	
	private String tipoCafe;
	private String maquinaNombre = "TUCAFE"; 
	private int balanceDisponible; 
	private int monedaEntrada;
	Scanner entrace = new Scanner(System.in);
	
	
	public  String gettipoCafe(){
		return tipoCafe;}
	public int getbalanceDisponible(){
		return balanceDisponible;} 
	public String getmaquinaNombre(){
		return maquinaNombre;}
	public int getmonedaEntrada(){
		return monedaEntrada;}
	
	public MaquinaCafetera(){
		
		
	}
	
	public void setBalanceDisponible(int money){
		balanceDisponible=money;}
	
	public String SelectCafe(){
		int select;	
		System.out.println("\t"+maquinaNombre+ "\n======================================"+ "\nBALANCE EN FONDO: "+balanceDisponible);
		
		System.out.println("\n CAFES DISPONIBLES EN LA MAQUINA: \n"+ "================= \n" + "Cafe Regular RD$10 [1] \n" +  "Cafe Expreso RD$15 [2] \n" + "CAPUCCINO    RD$25 [3] \n" + "MOCACCINO    RD$25 [4] \n");
		System.out.println("=================");
		System.out.print("SELECCIONAR: \n ");	
		select = entrace.nextInt();
		
		switch(select){
			case 1 : tipoCafe = "Cafe Regular"; break;
			case 2 : tipoCafe = "Cafe Expreso"; break;
			case 3 : tipoCafe = "CAPUCCINO"; break;
			case 4 : tipoCafe = "MOCACCINO"; break;
			default : tipoCafe = "Cafe Regular"; break;
		}
		
		return tipoCafe;
	}
	
	public int ControlMoneda(int coin){
		
		if(coin == 1 || coin == 5 || coin == 10 || coin == 25 ){ 
		balanceDisponible += coin;}
		
		else{balanceDisponible += 0;}
		System.out.println("\n BalanceDisponible: "+ balanceDisponible);
		
		return balanceDisponible;
	} 
	
	public void ShowResultado(){
		System.out.println("\n FACTURA: \n ");
		System.out.println("Tipo de Cafe: "+tipoCafe);
		
		switch(tipoCafe){
			case "Cafe Regular": System.out.println("\t\tPrecio: RD$10");break;
			case "Cafe Expreso": System.out.println("\t\tPrecio: RD$15");break;
			case "CAPUCCINO": System.out.println("\t\tPrecio: RD$25");break;
			case "MOCACCINO": System.out.println("\t\tPrecio: RD$25");break;
			default : System.out.println("\t\tPrecio: RD$10");break;
		}
		System.out.println("\n DISFRUTE SU "+tipoCafe);
		System.out.println("\n BALANCE ACTUAL: "+balanceDisponible);
		}
	
	public int ajustarBalance(String tipoCafe){
		
		switch(tipoCafe){
			case "Cafe Regular": balanceDisponible-=10;break;
			case "Cafe Expreso": balanceDisponible-=15;break;
			case "CAPUCCINO": balanceDisponible-=25;break;
			case "MOCACCINO": balanceDisponible-=25;break;
			default : balanceDisponible-=10;break;
		}
		return balanceDisponible;
	} 
		
}
class TUCAFE{
	public static void main(String[] args){
		int coin;
		int control =1;
		Scanner entrace = new Scanner(System.in);
		MaquinaCafetera caso = new MaquinaCafetera();
		caso.setBalanceDisponible(25);
		
		for(int trick=0; trick<=control; trick++){
			control+=1;
			System.out.print("");
			System.out.println("BALANCE: "+caso.getbalanceDisponible());
			System.out.print("INGRESE UN MONTO ||RD$1||RD$5||RD$10||RD$25|| PULSE 0 PARA UTILIZAR MONTO ACTUAL: ");
				coin=entrace.nextInt();
				
			if(caso.getbalanceDisponible()>9){
				caso.ControlMoneda(coin);
				caso.ajustarBalance(caso.SelectCafe());
		
				caso.ShowResultado();
			}else{
				System.out.println("\nPORFAVOR RECARGE SU BALANCE");
				System.out.println("=================================");
				caso.setBalanceDisponible(coin);
			}
		}
		
	}
	
}