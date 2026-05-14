package practico3;

public class Moto extends Vehiculo {

	int cilindrada;
	String tipoMotor;
	String modelo;

	public int getCilindrada() {
		return cilindrada;
	}

	public void setCilindrada(int cilindrada) {
		this.cilindrada = cilindrada;
	}

	public String getTipoMotor() {
		return tipoMotor;
	}

	public void setTipoMotor(String tipoMotor) {
		this.tipoMotor = tipoMotor;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Moto(int nroMotor, String color, String marca, int cilindrada, String tipoMotor, String modelo) {
		super(nroMotor, color, marca);
		this.cilindrada = cilindrada;
		this.tipoMotor = tipoMotor;
		this.modelo = modelo;
	}

}
