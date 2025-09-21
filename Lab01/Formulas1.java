// Jhoys A. Alcantara V.  100276330
// Formulas1.

public class Formulas1 {
	
	public static void main (String [] args)
	{
		double v0=2.5;
		double h= 10.8;
		double tax;
		double g =6.23;
		double tf0;
		double pf;
		double ax;
		double ex;
		
		ax = (-(2/g))*v0;
		ex=(2/g)*v0;
		pf= Math.pow(ex, 2);
		tax= (8*h)/g;
		
		tf0 = (ax + Math.sqrt(pf + tax))/2; tf0 = (ax - Math.sqrt(pf + tax))/2;
		
		System.out.println ("---Canculando tf---");
		System.out.println("El resultado de tf es el siguiente: " + tf0);
	}
}