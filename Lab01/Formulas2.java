// Jhoys A. Alcantara V.  100276330
// Formulas2.

public class Formulas2 {
	
	public static void main (String [] args)
	{
		double v0=2.5;
		double h=10.8;
		double tax;
		double g = 6.23;
		double tf1;
		double pf;
		double ax;
		double ex;
		
		ax = (-1/g)*v0;
		ex=(1/g)*v0;
		pf= Math.pow(ex, 2);
		tax= (2*h)/g;
		tf1 = (ax + Math.sqrt(pf + tax));
		
		System.out.println ("---Canculando tf---");
		System.out.println("El resultado de tf es el siguiente: " + tf1);
	}
}