package Proj_Donacion;

import java.util.HashMap;
import java.util.Map;

public class EstoqueSanguineo {

    private Map<String, Integer> estoque = new HashMap<>();

    public EstoqueSanguineo() {
        estoque.put("A+", 0);
        estoque.put("A-", 0);
        estoque.put("B+", 0);
        estoque.put("B-", 0);
        estoque.put("O+", 0);
        estoque.put("O-", 0);
        estoque.put("AB+", 0);
        estoque.put("AB-", 0);
    }

    public void atualizar(String tipo, int porcentagem) {
        estoque.put(tipo, porcentagem);
    }
}