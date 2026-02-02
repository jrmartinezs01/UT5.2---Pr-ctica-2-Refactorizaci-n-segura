import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class FacturadorTest {

    private final ByteArrayOutputStream salidaCapturada = new ByteArrayOutputStream();
    private final PrintStream salidaOriginal = System.out;

    @BeforeEach
    public void setUp() {
        System.setOut(new PrintStream(salidaCapturada));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(salidaOriginal);
    }

    @Test
    public void testFacturadorSalidaCompleta() throws Exception {
        Facturador.main(null);
        String salida = salidaCapturada.toString();

        // Verificar cabecera
        assertTrue(salida.contains("FACTURA DE ACTUACIONES"), 
            "Debe contener la cabecera 'FACTURA DE ACTUACIONES'");
        
        // Verificar cliente
        assertTrue(salida.contains("Cliente: Ayuntamiento de Badajoz"), 
            "Debe contener el cliente 'Ayuntamiento de Badajoz'");

        // Verificar BASE IMPONIBLE con valor exacto REAL
        assertTrue(salida.contains("BASE IMPONIBLE: 78800.0 euros"), 
            "Debe contener 'BASE IMPONIBLE: 78800.0 euros'");

        // Verificar IVA con valor exacto REAL (con coma decimal)
        assertTrue(salida.contains("IVA (21%): 16548,00 euros"), 
            "Debe contener 'IVA (21%): 16548,00 euros'");

        // Verificar TOTAL FACTURA con valor exacto REAL
        assertTrue(salida.contains("TOTAL FACTURA: 95348,00 euros"), 
            "Debe contener 'TOTAL FACTURA: 95348,00 euros'");

        // Verificar créditos obtenidos con valor exacto REAL
        assertTrue(salida.contains("Créditos obtenidos: 4468"), 
            "Debe contener 'Créditos obtenidos: 4468'");
    }

    @Test
    public void testValoresEsperados() throws Exception {
        Facturador.main(null);
        String salida = salidaCapturada.toString();

        // Verificar todos los valores esperados REALES
        assertAll("Verificar valores esperados exactos de la factura",
            () -> assertTrue(salida.contains("78800.0"), 
                "BASE IMPONIBLE debe ser 78800.0"),
            () -> assertTrue(salida.contains("16548") && salida.contains("IVA"), 
                "IVA (21%) debe ser 16548,00"),
            () -> assertTrue(salida.contains("95348") && salida.contains("TOTAL FACTURA"), 
                "TOTAL FACTURA debe ser 95348,00"),
            () -> assertTrue(salida.contains("4468"), 
                "Créditos obtenidos deben ser 4468")
        );
    }

    @Test
    public void testEstructuraFactura() throws Exception {
        Facturador.main(null);
        String salida = salidaCapturada.toString();

        // Verificar que contiene los elementos estructurales mínimos
        assertTrue(salida.contains("FACTURA DE ACTUACIONES"), 
            "Debe tener cabecera");
        assertTrue(salida.contains("Cliente:"), 
            "Debe mostrar el cliente");
        assertTrue(salida.contains("BASE IMPONIBLE:"), 
            "Debe mostrar base imponible");
        assertTrue(salida.contains("IVA"), 
            "Debe mostrar IVA");
        assertTrue(salida.contains("TOTAL FACTURA:"), 
            "Debe mostrar total de factura");
        assertTrue(salida.contains("Créditos obtenidos:"), 
            "Debe mostrar créditos obtenidos");
    }

    @Test
    public void testConciertosPresentes() throws Exception {
        Facturador.main(null);
        String salida = salidaCapturada.toString();

        // Verificar que aparecen los conciertos realizados
        assertTrue(salida.contains("Tributo Robe"), 
            "Debe mostrar el concierto 'Tributo Robe'");
        assertTrue(salida.contains("Magia Knoppler"), 
            "Debe mostrar el concierto 'Magia Knoppler'");
        assertTrue(salida.contains("Demonios Rojos"), 
            "Debe mostrar el concierto 'Demonios Rojos'");
    }
}