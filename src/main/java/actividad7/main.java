package actividad7;

public class main {
	String resumen;
	
	public static void main(String[] args) {
		
	     manga manga1 = new manga(
	           "El Principito", "Antoine de Saint-Exupéry", 30, 23, 22, "Jorge Lopez");
	     
	   
	     
	        manga1.Devolucion();
	        manga1.Prestamo();
	        
	        System.out.println("Prestados manga1: " + manga1.getPrestados());
	        manga1.Devolucion();
	        
	        System.out.println();
	     manga manga2 = new manga(
	    		  "Martin Fierro", "Jose Hernandez", 70, 20, 27, "Luis Lopez");
	   
	        manga2.Devolucion();
	        manga2.Prestamo();
	        
	        
	     audiolibro audiolibro1 = new audiolibro(
	    		 "Cien años de soledad", "Gabriel Garcia Marquez", 30, 70, 10, "Juan Valdez"
	    		 );
	     
	     audiolibro audiolibro2 = new audiolibro(
	    		 "Harry Potter", "JK ROWLING", 60, 30, 80, "Noelia Martinez"
	    		 );
	     
	     System.out.println("=== Manga 1 ===");
	     System.out.println(manga1);

	     System.out.println();

	     System.out.println("=== Manga 2 ===");
	     System.out.println(manga2);

	     System.out.println();

	     System.out.println("=== Audio libro 1 ===");
	     System.out.println(audiolibro1);

	     System.out.println();

	     System.out.println("=== Audio libro 2 ===");
	     System.out.println(audiolibro2);
	     }
}
