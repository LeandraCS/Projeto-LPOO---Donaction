package Proj_Donacion;

import java.util.HashMap;
import java.util.Map;

public class CadastroService {

    private Map<String, Doador> doadores = new HashMap<>();
    private Map<String, Hemocentro> hemocentros = new HashMap<>();

    public void cadastrarDoador(Doador d) {
        doadores.put(d.getCpf(), d);
    }

    public void cadastrarHemocentro(Hemocentro h) {
        hemocentros.put(h.getCpf(), h);
    }

    public Doador buscarDoador(String cpf) {
        return doadores.get(cpf);
    }

    public Hemocentro buscarHemocentro(String id) {
        return hemocentros.get(id);
    }
}
