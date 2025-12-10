package Proj_Donacion;

public class RestricaoDoacao {
	  public static boolean podeDoar(Doador d) {

	        if (d.getUltimaDoacao() == null) return true;

	        return true; // apenas ilustrativo
	    }

}
