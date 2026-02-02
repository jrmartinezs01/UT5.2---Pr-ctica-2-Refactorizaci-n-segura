public class Facturador {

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

		for(int i = 0; i < actuacionesRealizadas.length; i++){
			Integer indiceConcierto = actuacionesRealizadas[i][0];
			Double importeActuacion = 0d;

			switch (conciertos[indiceConcierto][1]){
				case "heavy":
					importeActuacion = BASE_HEAVY;
					if (actuacionesRealizadas[i][1] > UMBRAL_HEAVY)
						importeActuacion += EXTRA_HEAVY * (actuacionesRealizadas[i][1] - UMBRAL_HEAVY);
					break;
				case "rock":
					importeActuacion = BASE_ROCK;
					if (actuacionesRealizadas[i][1] > UMBRAL_ROCK)
						importeActuacion += EXTRA_ROCK * (actuacionesRealizadas[i][1] - UMBRAL_ROCK);
					break;
				default:
					throw new Exception("Tipo de concierto desconocido.");
			}
			
			totalFactura += importeActuacion;

			creditos += Math.max(actuacionesRealizadas[i][1] - UMBRAL_CREDITOS, 0);
			if (conciertos[indiceConcierto][1].equals("heavy"))
				creditos += actuacionesRealizadas[i][1] / DIVISOR_CREDITOS_HEAVY;

			System.out.println("\tConcierto: " + conciertos[indiceConcierto][0]);
			System.out.println("\t\tAsistentes: " + actuacionesRealizadas[i][1]);
		}
		System.out.println("BASE IMPONIBLE: " + totalFactura + " euros");
		System.out.printf("IVA (21%%): %.2f euros\n", totalFactura * IVA);
		System.out.printf("TOTAL FACTURA: %.2f euros\n", totalFactura * MULTIPLICADOR_TOTAL);
		System.out.println("Créditos obtenidos: " + creditos);
	}
}