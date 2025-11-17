package Practicatema2;

public class test_biblioteca
{
	public static void main(String[] args)
	{
		Autor autor1 = new Autor();
		libro libro1 = new libro("hola", autor1 , 2012, "yo", 300);

		System.out.println("El libro " + libro1.gettituloe() + " del año " + libro1.getpublicacion() + " lo escribio " + libro1.getautor().getnombre());
		
		
		
	}

}
