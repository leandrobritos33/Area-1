package practico3;

public abstract class Persona {

	String nombre;
	String apelido;
	int cedula;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApelido() {
		return apelido;
	}

	public void setApelido(String apelido) {
		this.apelido = apelido;
	}

	public int getCedula() {
		return cedula;
	}

	public void setCedula(int cedula) {
		this.cedula = cedula;
	}

	public Persona(String nombre, String apelido, int cedula) {
		super();
		this.nombre = nombre;
		this.apelido = apelido;
		this.cedula = cedula;
	}

}
