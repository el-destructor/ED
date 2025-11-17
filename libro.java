package Practicatema2;

public class libro
{
	private String titulo;
	private Autor autor;
	private int publicacion;
	private String editorial;
	private int paginas;
	
	
	public libro()
	{
		this.titulo="";
		this.autor= null;
		this.publicacion=0;
		this.editorial="";
		this.paginas=0;
	}
	
	public libro(String titulo, Autor autor, int publicacion, String editorial, int paginas) 
	{
		this.titulo = titulo;
		this.autor = autor;
		this.publicacion = publicacion;
		this.editorial = editorial;
		this.paginas = paginas;
	}
	
	
	
	public String gettituloe() 
	{
		return this.titulo;
	}
	
	public Autor getautor() 
	{
		return this.autor;
	}
	
	public int getpublicacion() 
	{
		return this.publicacion;
	}
	
	public String geteditorial() 
	{
		return this.editorial;
	}
	public int getpaginas() 
	{
		return this.paginas;
	}
	
	
	public void settitulo(String titulo) 
	{
	this.titulo = titulo;
	}
	
	public void setautor(Autor autor) 
	{
	this.autor = autor;
	}
	
	public void setpublicacion(int publicacion) 
	{
	this.publicacion = publicacion;
	}
	
	public void seteditorial(String editorial) 
	{
	this.editorial = editorial;
	}	
	public void setpaginas(int paginas) 
	{
	this.paginas = paginas;
	}
}
