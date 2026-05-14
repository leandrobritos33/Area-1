package practico3;

public class Auto extends Vehiculo {

	String modelo;
	String tamanio;
	int puertas;

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getTamanio() {
		return tamanio;
	}

	public void setTamanio(String tamanio) {
		this.tamanio = tamanio;
	}

	public int getPuertas() {
		return puertas;
	}

	public void setPuertas(int puertas) {
		this.puertas = puertas;
	}

	public Auto( int nroMotor, String color, String marca ,String modelo, String tamanio, int puertas) {
		super(nroMotor ,color, marca);
		this.modelo = modelo;
		this.tamanio = tamanio;
		this.puertas = puertas;
	}

}
