package epn.edu.ec.codequest;

public class Retos_teoricos extends Reto {

	private String [] opcionesRespuesta;
	private String respuestaCorrecta;
	private String preguntaFormada;
	
	
	

	public Retos_teoricos(String idReto, String preguntaAnalisis, boolean estadoCompleto, String[] opcionesRespuesta,
			String respuestaCorrecta) {
		super(idReto, preguntaAnalisis, estadoCompleto);
		this.opcionesRespuesta = opcionesRespuesta;
		this.respuestaCorrecta = respuestaCorrecta;
	}
     
	public Retos_teoricos() {
		// TODO Auto-generated constructor stub
	}

	
	// ===================================================================================
	@Override
	public void crearPregunta() {
		
		StringBuilder armada = new StringBuilder();
        armada.append("[").append(this.getIdReto()).append("] ")
              .append(this.getPreguntaAnalisis()).append("\n");

        char letra = 'A';
        for (int i = 0; i < this.opcionesRespuesta.length; i++) {
            armada.append(letra).append(") ").append(this.opcionesRespuesta[i]).append("\n");
            letra++;
        }

        this.preguntaFormada = armada.toString();
		
		
		// TODO Auto-generated method stub
		
	}

	// ===================================================================================
	@Override
	public void presentarPregunta() {
		// TODO Auto-generated method stub
		System.out.println("\n=== RETO TEÓRICO [" + this.getIdReto() + "] ===");
	    System.out.println("Pregunta: " + this.getPreguntaAnalisis() + "\n");

	    char letra = 'A';

	    // Aplicación de for-each para mostrar las opciones sin repetir código
	    for (String opcion : this.opcionesRespuesta) {
	        System.out.println(letra + ") " + opcion);
	        letra++;
	    }
		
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
		
	int contadorRespuestas=0;
    	
    	switch(nivelEstudinate) {
    	
    	case "Principiante":
    		char[] respuestasValidasB = {'A', 'B', 'C', 'A', 'B', 'C', 'A', 'B', 'C', 'A'};
    		
    		for(int i=0;i<respuestasValidasB.length;i++) {
    			
    			if (respuestasValidasB[i]==respuestasUsuario[i]) {
    				System.out.println((i+1)+" Pregunta: Respuesta Valida ^_^" );
    				contadorRespuestas++;
    			}else {
    				System.out.println((i+1)+" Pregunta: Respuesta Invalida T_T" );
    			}
    			
    		}
    		
    		break;
    		
    	
    	case "Intermedio":
    		
    		char[] respuestasValidasI= {'A', 'A', 'B', 'C', 'A'};
    			for(int i=0;i<respuestasValidasI.length;i++) {
    			
    			if (respuestasValidasI[i]==respuestasUsuario[i]) {
    				System.out.println((i+1)+" Pregunta: Respuesta Valida ^_^" );
    				contadorRespuestas++;
    			}else {
    				System.out.println((i+1)+" Pregunta: Respuesta Invalida T_T" );
    			}
    			
    		}
    		
        	break;
        	
        	
    	case "Avanzado":
    		char[] respuestasValidasA= {'B', 'A', 'C'};
    		
    			for(int i=0;i<respuestasValidasA.length;i++) {
    			
    			if (respuestasValidasA[i]==respuestasUsuario[i]) {
    				System.out.println((i+1)+" Pregunta: Respuesta Valida ^_^" );
    				contadorRespuestas++;
    			}else {
    				System.out.println((i+1)+" Pregunta: Respuesta Invalida T_T" );
    			}
    			
    		}
    		
        	break;
    	
    	
    	}
		
		
		return false;
	}

}
