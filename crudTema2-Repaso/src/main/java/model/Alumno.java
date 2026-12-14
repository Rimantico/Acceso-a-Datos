package model;

public class Alumno {
	
	// Enumerators
	
	public enum Estado{
		APROBADO,SUSPENSO,REVISION
	}
	
	
	// Attributes
	
	private int numMatricula;
	private String nombre;
	private String fechaNacimiento;
	private int tlfn;
	private Estado estado;
	
	// Constructor
	
	public Alumno(int numMatricula, String nombre, String fechaNacimiento, int tlfn, Estado estado) {
		this.numMatricula = numMatricula;
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.tlfn = tlfn;
		this.estado = estado;
	}
	
	public Alumno(String nombre, String fechaNacimiento, int tlfn, Estado estado) {
		super();
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.tlfn = tlfn;
		this.estado = estado;
	}

	
	// Getters and Setters

	public int getNumMatricula() {
		return numMatricula;
	}

	public void setNumMatricula(int numMatricula) {
		this.numMatricula = numMatricula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public int getTlfn() {
		return tlfn;
	}

	public void setTlfn(int tlfn) {
		this.tlfn = tlfn;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	// Methods
	@Override
	public String toString() {
		return "Alumno numMatricula=" + numMatricula + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento
				+ ", tlfn=" + tlfn + ", estado=" + estado ;
	}
	
	
	

}
