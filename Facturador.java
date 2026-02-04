import java.util.*;

public class Facturador {

	// Record para actuaciones
	record Actuacion(Integer indiceConcierto, Integer asistentes) {}

	// Enum para tipos de concierto
	enum TipoConcierto {
		HEAVY,
		ROCK;
		
		public static TipoConcierto fromString(String tipo) {
			return TipoConcierto.valueOf(tipo.trim().toUpperCase());
		}
	}

	// Constantes para bases de precio
	static final double BASE_HEAVY = 4000.0;
	static final double BASE_ROCK = 3000.0;
	
	// Constantes para umbrales de asistentes
	static final int UMBRAL_HEAVY = 500;
	static final int UMBRAL_ROCK = 1000;
	
	// Constantes para extras por asistente adicional
	static final double EXTRA_HEAVY = 20.0;
	static final double EXTRA_ROCK = 30.0;
	
	// Constantes para créditos
	static final int UMBRAL_CREDITOS = 500;
	static final int DIVISOR_CREDITOS_HEAVY = 5;
	
	// Constantes para IVA
	static final double IVA = 0.21;
	static final double MULTIPLICADOR_TOTAL = 1.21;

	// Repertorio de conciertos del grupo
	static String[][] conciertos = {
		 {"Tributo Robe", "heavy"}
		,{"Homaneje Queen", "rock"}
		,{"Magia Knoppler", "rock"}
		,{"Demonios Rojos", "heavy"}
	};

	// Actuaciones realizadas indicando el concierto ofrecido y audiencias obtenidas.
	static Integer[][] actuacionesRealizadas = {{0, 2000}, {2, 1200}, {0, 950}, {3, 1440}};

	static String cliente = "Ayuntamiento de Badajoz";

	public static void main(String[] args) throws Exception{
		Double totalFactura = 0d;
		Integer creditos = 0;

		System.out.println("FACTURA DE ACTUACIONES");
		System.out.println("Cliente: " + cliente);
		
		List<Actuacion> listaActuaciones = crearListaActuaciones(actuacionesRealizadas);

		for(Actuacion actuacion : listaActuaciones){
			Integer indiceConcierto = actuacion.indiceConcierto();
			Integer asistentes = actuacion.asistentes();

			TipoConcierto tipoConcierto = TipoConcierto.fromString(conciertos[indiceConcierto][1]);

			totalFactura += calcularImporteActuacion(tipoConcierto, asistentes);
			creditos += calcularCreditos(tipoConcierto, asistentes);

			System.out.println("\tConcierto: " + conciertos[indiceConcierto][0]);
			System.out.println("\t\tAsistentes: " + asistentes);
		}
		System.out.println("BASE IMPONIBLE: " + totalFactura + " euros");
		System.out.printf("IVA (21%%): %.2f euros\n", totalFactura * IVA);
		System.out.printf("TOTAL FACTURA: %.2f euros\n", totalFactura * MULTIPLICADOR_TOTAL);
		System.out.println("Créditos obtenidos: " + creditos);
	}
	
	public static List<Actuacion> crearListaActuaciones(Integer[][] actuaciones){
		List<Actuacion> listaActuaciones = new ArrayList<>();
		for(Integer[] actuacion : actuaciones){
			Integer indiceConcierto = actuacion[0];
			Integer asistentes = actuacion[1];
			listaActuaciones.add(new Actuacion(indiceConcierto, asistentes));
		}
		return listaActuaciones;
	}
	
	private static Double calcularImporteActuacion(TipoConcierto tipo, Integer asistentes) {
		Double importeActuacion = 0d;
		
		switch (tipo) {
			case HEAVY:
				importeActuacion = BASE_HEAVY;
				if (asistentes > UMBRAL_HEAVY)
					importeActuacion += EXTRA_HEAVY * (asistentes - UMBRAL_HEAVY);
				break;
			case ROCK:
				importeActuacion = BASE_ROCK;
				if (asistentes > UMBRAL_ROCK)
					importeActuacion += EXTRA_ROCK * (asistentes - UMBRAL_ROCK);
				break;
		}
		
		return importeActuacion;
	}
	
	private static Integer calcularCreditos(TipoConcierto tipo, Integer asistentes) {
		Integer creditos = Math.max(asistentes - UMBRAL_CREDITOS, 0);
		
		if (tipo == TipoConcierto.HEAVY) {
			creditos += asistentes / DIVISOR_CREDITOS_HEAVY;
		}
		
		return creditos;
	}
}