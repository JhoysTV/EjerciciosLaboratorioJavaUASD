import java.io.*;
import java.util.Vector;


class Cliente{
	private String Nombre;
	private String codigo;
	private String telefono;
	
	public Cliente(String name, String code, String tel){
	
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


