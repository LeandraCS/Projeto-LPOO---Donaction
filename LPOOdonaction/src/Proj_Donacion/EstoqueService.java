package Proj_Donacion;

public class EstoqueService {
	public void atualizar(Hemocentro h, String tipo, int porcentagem) {
	        h.getEstoque().atualizar(tipo, porcentagem);
	    }
}
