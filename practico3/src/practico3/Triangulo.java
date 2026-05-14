package practico3;

public class Triangulo extends FormaGeometrica {

	int lados;
	int vertices;
	String tipo;

	public int getLados() {
		return lados;
	}

	public void setLados(int lados) {
		this.lados = lados;
	}

	public int getVertices() {
		return vertices;
	}

	public void setVertices(int vertices) {
		this.vertices = vertices;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Triangulo(double perimetro, double area, String color, int lados, int vertices, String tipo) {
		super(perimetro, area, color);
		this.lados = lados;
		this.vertices = vertices;
		this.tipo = tipo;
	}

}
