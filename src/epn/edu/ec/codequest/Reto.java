package epn.edu.ec.codequest;

public abstract class Reto {

	private String idReto;
	private String preguntaAnalisis;
	private boolean estadoCompleto;
	

	public Reto(String idReto, String preguntaAnalisis, boolean estadoCompleto) {
		super();
		this.idReto = idReto;
		this.preguntaAnalisis = preguntaAnalisis;
		this.estadoCompleto = estadoCompleto;
	}
	
	
	public String getIdReto() {
		return idReto;
	}


	public String getPreguntaAnalisis() {
		return preguntaAnalisis;
	}

	

	public Reto() {
		// TODO Auto-generated constructor stub
	}
	
	
	public abstract void crearPregunta();
	public abstract void presentarPregunta();
	public abstract void analogiaPorPregunta();
	public abstract boolean evaluarPregunta(String nivelEstudinate, char[] respuestasUsuario);

}
