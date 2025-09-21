import java.io.*;
import java.util.Vector;


class Cliente{
	private String Nombre;
	private String codigo;
	private String telefono;
	
	Cliente(String name, String code, String tel){
	
		this.Nombre = name;
		this.codigo = code;
		this.telefono = tel;	
	}
	
	public String getNombre(){
		return Nombre;
	}
	
	public String getCodigo(){
		return codigo;
	}
	
	public String getTelefono(){
		return telefono;
	}
}

class Producto{
	private String Nombre;
	private float precio;
	
	Producto(String name, float price){
	this.Nombre = name;
	this.precio = price;	
	}
	
	public String getProducto(){
		return Nombre;
	}
	
	public float getPrecio(){
		return precio;
	}	
}


class Factura
{		
	String fecha;
	int numero;
	Cliente cliente;
	Vector<Producto> producto;
	
	public Factura(String date, int num, Cliente client)
	{
		this.fecha = date;
		this.numero = num;
		this.cliente = client;
		this.producto = new Vector<Producto>();	
	}
	
	public Factura(String date, int num, Cliente client, Vector<Producto> productos)
	{
		this.fecha = date;
		this.numero = num;
		this.cliente = client;
		this.producto = productos;	
	}

	public String getFecha()
	{
		return fecha;
	}
	
	public int getNumero()
	{
		return numero;
	}
	
	public Cliente getCliente()
	{
		return cliente;
	}
	
	public void mostrar()
	{
		System.out.print("===================================================================\n");
		System.out.print("		FACTURA: \n"
						+ "		NCF: " + numero +
						"\n Cliente No. " + cliente.getCodigo() + " - " + cliente.getNombre() +

						"\nProductos: 	Precio:\n\n");
		float total=0;
		for (int i=0; i < producto.size(); i++) { 			
		System.out.println(producto.get(i).getProducto() + " RD$ " + producto.get(i).getPrecio());
		total += producto.get(i).getPrecio();
		} 	
		
		System.out.print("\nTotal a pagar RD$ " + total);
	}
}

public class JhoysFactura
{

	public static void main(String[] args)
	{
          
          Cliente miCliente = new Cliente("26348","Jhoys Alcantara","C/2da #17 El Milloncito" ,"829-869-5312");
          
          Producto miProducto = new Producto(2,"Procesadores",70000);
		  Producto miProducto1 = new Producto(1,"Mother Board",80000);
		  Producto miProducto2 = new Producto(1,"Case ATX MID",35000);
		  Producto miProducto3 = new Producto(1,"Power Suply",40000);
		  Producto miProducto4 = new Producto(1,"Ups 750 Va",20000);
		  
		  Producto []unProducto = new Producto[5];
		  unProducto[0]=miProducto;
		  unProducto[1]=miProducto1;
		  unProducto[2]=miProducto2;
		  unProducto[3]=miProducto3;
		  unProducto[4]=miProducto4;
		  
		  Factura miFactura = new Factura("Intel Corp.","calle 1ra #24 Gazcue","Santo Domingo","809-254-2770","24",
	"01/03/2019",unProducto,miCliente);
          miFactura.verFactura();
           
          
	}
	}

