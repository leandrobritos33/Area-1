package practico3;

public class Alumno extends Persona {

	int nota;
	int numLista;
	String curso;

	public int getNota() {
		return nota;
	}

	public void setNota(int nota) {
		this.nota = nota;
	}

	public int getNumLista() {
		return numLista;
	}

	public void setNumLista(int numLista) {
		this.numLista = numLista;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public Alumno(String nombre, String apelido, int cedula, int nota, int numLista, String curso) {
		super(nombre, apelido, cedula);
		this.nota = nota;
		this.numLista = numLista;
		this.curso = curso;
	}

}
