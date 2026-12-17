package epn.edu.ec.codequest;


public class Retos_Practicos extends Reto {

	private String fragmentoCodigo;
	private String respuestaEsperdad;
	private String preguntaFormada;
	
	
	public Retos_Practicos(String idReto, String preguntaAnalisis, boolean estadoCompleto, String fragmentoCodigo,
			String valoracionRespuesta) {
		super(idReto, preguntaAnalisis, estadoCompleto);
		this.fragmentoCodigo = fragmentoCodigo;
		this.respuestaEsperdad = respuestaEsperdad;
	}

	public Retos_Practicos() {
		// TODO Auto-generated constructor stub
	}

	
	// ===================================================================================
	@Override
	public void crearPregunta() {
		
		StringBuilder armada = new StringBuilder();

        armada.append("\n=== RETO PRÁCTICO [").append(this.getClass()).append("] ===\n");
        armada.append("Instrucción: ").append(this.getPreguntaAnalisis()).append("\n");

        if (this.fragmentoCodigo != null && !this.fragmentoCodigo.isEmpty()) {
            armada.append("\n--- Fragmento / Código ---\n");
            armada.append(this.fragmentoCodigo).append("\n");
            armada.append("--------------------------\n");
        }
        this.preguntaFormada = armada.toString();
		
		// TODO Auto-generated method stub
		
	}

	
	// ===================================================================================
	@Override
	public void presentarPregunta() {
		// TODO Auto-generated method stub
		
	}
	
	
	// ===================================================================================
	@Override
	public void analogiaPorPregunta() {
		// TODO Auto-generated method stub
		
	}
	
	
	
	// ===================================================================================

	@Override
	public boolean evaluarPregunta(String nivelEstudinate, char[] respuestasUsuario) {
		// TODO Auto-generated method stub
		return false;
	}

	

}
