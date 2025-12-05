package endes.examen;

public class Cliente {
	private String dni;
	private int puntos;
	public String getDni() {
		return dni;
	}
	public int getPuntos() {
		return puntos;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public void setPuntos(int puntos) {
		this.puntos = puntos;
	}
	public Cliente(String dni, int puntos) {
		super();
		this.dni = dni;
		this.puntos = puntos;
	}

}
