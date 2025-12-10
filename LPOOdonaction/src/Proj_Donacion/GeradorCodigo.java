package Proj_Donacion;

public class GeradorCodigo {
public static String gerarTicket() {
	return "TCK-" + System.currentTimeMillis();
	    }
}
