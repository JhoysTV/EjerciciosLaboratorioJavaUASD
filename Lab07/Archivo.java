/*	Jhoys A. Alcantara V.
	Matricula: 100276330.
	Laboratorio No.07.
*/
import java.util.*;
import java.io.*;
class Clientes{
	private String cedula="";
	private String nombre="";
	private String estado="";
	private String fechaNacimineto="";
	private String estadoCivil="";
	private ArrayList<Clientes> clientelist;
	private BufferedReader bReader;

public Clientes(){
	
}

public Clientes(String p_cedula,String p_nombre,String p_estado,String p_fechanacimiento,String p_estadocivil){
	cedula=p_cedula;
	nombre=p_nombre;
	estado=p_estado;
	fechaNacimineto=p_fechanacimiento;
	estadoCivil=p_estadocivil;
	
	}
	
	public ArrayList<Clientes> getClienteList(){return clientelist;}
	public String getCedula(){return cedula;}
	public String getNombre(){return nombre;}
	public String getEstado(){return estado;}
	public String getFechaN(){return fechaNacimineto;}
	public String getEstadoCivil(){return estadoCivil;}

public void Leer(){
	
	try{
		String Archivo="clientes.txt";
		bReader = new BufferedReader(new FileReader(Archivo));
		clientelist= new ArrayList<Clientes>();
		String linea = null;
		while((linea = bReader.readLine())!=null){
			String[] datos = linea.split("\\|");
			cedula = datos[0];	
			nombre = datos[1];
			estado = datos[2];
			fechaNacimineto = datos[3];
			estadoCivil = datos[4];
			clientelist.add(new Clientes(cedula,nombre,estado,fechaNacimineto,estadoCivil));
		}
			
	}
		
	catch(Exception ex)	{System.out.println("IOException"+ex);}
	}

public String toString(){
	String resul= "Cedula: "+cedula+"\tNombre y Apellido: "+nombre+"\tEstado: "+estado+"\tFecha Nacimiento: "+fechaNacimineto+"\tEstado Civil: "+estadoCivil;
	return resul;
}

public void mostrar(){
	for(Clientes p: clientelist){System.out.println(p);}
	}	
}

class Cuenta{
	private String cedula="";
	private String numeroCuenta="";
	private String tipo="";
	private double balance;
	private ArrayList<Cuenta> cuentalist;
	private BufferedReader bReader;

public Cuenta(){
}

public Cuenta(String p_cedula,String p_numeroCuenta,String p_tipo,double p_balance){
	cedula=p_cedula;
	numeroCuenta=p_numeroCuenta;
	tipo=p_tipo;
	balance=p_balance;
}

	public String getCedula(){return cedula;}
	public String getNumeroCuenta(){return numeroCuenta;}
	public String getTipo(){return tipo;}
	public double getBalance(){return balance;}
	public ArrayList<Cuenta> getCuentaList(){return cuentalist;}

public void Leer(){
	
	try{
		String Archivo="cuentas.txt";
		bReader = new BufferedReader(new FileReader(Archivo));
		cuentalist = new ArrayList<Cuenta>();
		String linea = null;
		while((linea = bReader.readLine())!=null){
			String[] datos = linea.split("\\|");
			cedula = datos[0];	
			numeroCuenta = datos[1];
			tipo = datos[2];
			balance = Double.parseDouble(datos[3]);
			cuentalist.add(new Cuenta(cedula,numeroCuenta,tipo,balance));
			}
		}
		
	catch(Exception ex)	{System.out.println("IOException"+ex);}
	}
	
public String toString(){
	String resul="Identificador: "+cedula+"\tNumero Cuenta: "+numeroCuenta+"\tTipo Cuenta: "+tipo+"\tBalance: "+balance;
	return resul;
	}

public void mostrar(){
	for(Cuenta p: cuentalist){System.out.println(p);}
	}
}

class Balance{
	private Cuenta objCuenta;
	private Clientes objCliente;
	private String cedula="";
	private String nombre="";
	private String numeroCuenta="";
	private String tipo="";
	private double balance;

public Balance(Clientes unCliente,Cuenta unaCuenta){
	objCliente=unCliente;
	objCuenta=unaCuenta;
	}
public String getCedula(){return objCliente.getCedula();}
	public String getNombre(){return objCliente.getNombre();}
	public String getNumeroCuenta(){return objCuenta.getNumeroCuenta();}
	public String getTipo(){return objCuenta.getTipo();}
	public double getBalance(){return objCuenta.getBalance();}
	
public void getData() {
	for(int i = 0;i < objCliente.getClienteList().size();i++)
	{
		if(!objCliente.getClienteList().get(i).getEstado().equals("NO")) {
		cedula = objCliente.getClienteList().get(i).getCedula();
		nombre =objCliente.getClienteList().get(i).getNombre();
		}
	}
	
	for(int i = 0;i < objCuenta.getCuentaList().size();i++)
	{
		if(objCuenta.getCuentaList().get(i).getBalance()>=10000 ) {
			if (!objCuenta.getCuentaList().get(i).getCedula().equals(cedula)) return;
			numeroCuenta= objCuenta.getCuentaList().get(i).getNumeroCuenta();
			 if(objCuenta.getCuentaList().get(i).getTipo().equals("AHORRO")) {
				 tipo=objCuenta.getCuentaList().get(i).getTipo();
				 balance=objCuenta.getCuentaList().get(i).getBalance();
			 }
		}
	}
}

public String toString(){
	getData();
	String resul ="Numero Cuenta: "+numeroCuenta+"\tNombres: "+nombre+"\tTipo: "+tipo+"\tBalance: "+balance;
	return resul;
	}
	
public void Guarda(){
	String Archivo ="Balance.txt";
	PrintWriter pWriter =null;
	String datos= numeroCuenta+","+nombre+","+","+tipo+","+balance;
	
	try{File fArchivo = new File(Archivo);
	pWriter = new PrintWriter(new BufferedWriter (new FileWriter(Archivo,true)));
	pWriter.println();

	if(!fArchivo.exists())
		{fArchivo.createNewFile();}
	
	else {pWriter.append(datos);}
	pWriter.close();
		}
	catch(Exception ex){System.out.println("Error "+ex);
	}
  }
}

public class Archivo {

public static void main(String args[]){
	Clientes unCliente = new Clientes();
	Cuenta unaCuenta = new Cuenta();
	unCliente.Leer();
	unaCuenta.Leer(); 
	Balance unBalance = new Balance(unCliente,unaCuenta);
	System.out.println(unBalance.toString());
	unBalance.Guarda();
	}
}