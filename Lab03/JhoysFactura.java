// Jhoys A. Alcantara V. -- 100276330. Laboratorio de Programacion II.
 
import java.io.*;

class Producto{
	private int j_Cantidad;
	private String j_NombreProducto;
	private double j_Precio;
	
	public Producto(int p_cantidad,String p_nombre,double p_precio){
	 j_Cantidad = p_cantidad;
	 j_NombreProducto = p_nombre;
	 j_Precio = p_precio;	
	}
	public int getCantidadProducto(){
		return j_Cantidad;
		}
	public String getNombreProducto(){
		return j_NombreProducto;
		}
	public double getPrecioProducto(){
		return j_Precio;
		}
	public double getValorProducto(){
		return j_Precio*(double)j_Cantidad;
		}
		
}

class Cliente{
	private String j_NombreClente ;
	private String j_Direccion;
	private String j_Telefono;
	private String j_IdCliente;
	
	public Cliente(String p_idcliente,String p_nombre ,String p_direccion ,String p_telefono){
	 j_IdCliente= p_idcliente;
	 j_NombreClente = p_nombre ;
	 j_Direccion = p_direccion;
	 j_Telefono = p_telefono;
		
	}
	
	public String getIDCliente(){
		return j_IdCliente;
		}
	public String getNombreCliente(){
		return j_NombreClente;
		}
	public String getDireccionCliente(){
		return j_Direccion;
		}
	public String getTelefonoCliente(){
		return j_Telefono;
		}
	}

	
class Factura{
	
	private String j_NombreEmpresa;
	private String j_DireccionEmpresa;
	private String j_Ciudad;
	private String j_TelefonoEmpresa;
	private String j_numFactura;
	private String j_Fecha;
	private Producto []objProducto;
	private Cliente objCliente;
	
	public Factura(String p_nempresa,String p_dirempresa,String p_ciudad,String p_telempresa,String p_numfact,String fecha,Producto []p_producto,Cliente p_cliente){
	
	j_NombreEmpresa = p_nempresa;
	j_DireccionEmpresa = p_dirempresa;
	j_Ciudad = p_ciudad;
	j_TelefonoEmpresa=p_telempresa;
	j_numFactura = p_numfact;
	j_Fecha = fecha;
	objProducto = p_producto;
	objCliente = p_cliente;	
	
	}

	
	public void verFactura()
	{
	
	System.out.println("\nFACTURA");
	System.out.println("*****************************************************************************");
	System.out.println("Nombre Empresa: " +j_NombreEmpresa+" \t\t\t\t\t Fecha: "+j_Fecha);
	System.out.println("Direccion Empresa: " +j_DireccionEmpresa+" \t\t Numero Factura: "+ j_numFactura);
	System.out.println("Provincia Empresa: " +j_Ciudad+"\t\t\t\t ClienteID: "+objCliente.getIDCliente());
	System.out.println("Telefono Empresa: " +j_TelefonoEmpresa);
	System.out.println("-------------------------------------------------------------------------------");
	System.out.println("Nombre del Cliente: " +objCliente.getNombreCliente());
	System.out.println("Direccion del Cliente: " +objCliente.getDireccionCliente());
	System.out.println("Telefono del Cliente: " +objCliente.getTelefonoCliente());
	System.out.println("*******************************************************************************");
	double suma=0D;
	System.out.print("Cantidad \t Descripcion \t Precio Unidad \t Importe\n");
	
	
	for(int i=0;i<objProducto.length;i++)
	{
    System.out.print("  " +objProducto[i].getCantidadProducto());
	System.out.print("\t\t" +objProducto[i].getNombreProducto());
	System.out.print("\t " +objProducto[i].getPrecioProducto());
	System.out.print("\t " +objProducto[i].getValorProducto()+ "\n");   
	
		suma+=objProducto[i].getValorProducto();
	}
	System.out.println("\n-------------------------------------------------------------------------------");
	System.out.print("Total: "+suma);	
	System.out.println("\n-------------------------------------------------------------------------------");
	}
		
}

public class JhoysFactura
{

	public static void main(String[] args)
	{
          
          Cliente miCliente = new Cliente("100276330","Jhoys Alcantara","C/2da #17 El Milloncito" ,"829-869-5312");
          
          Producto miProducto = new Producto(1,"Elemento Numero1",200);
		  Producto miProducto1 = new Producto(1,"Elemento Numero2",200);
		  Producto miProducto2 = new Producto(1,"Elemento Numero3",200);
	
		  
		  Producto []unProducto = new Producto[3];
		  unProducto[0]=miProducto;
		  unProducto[1]=miProducto1;
		  unProducto[2]=miProducto2;
	
		  
		  Factura miFactura = new Factura("Cccomputer.","calle Principal #24 Sabana Perdidia","Santo Domingo Norte","809-590-1810","1111","01/03/2019",unProducto,miCliente);
          miFactura.verFactura();
          
	}
	}