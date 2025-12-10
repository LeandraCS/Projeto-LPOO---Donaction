package Proj_Donacion;

import java.util.ArrayList;
import java.util.List;

public class Chat {

    private String cpfDoador;
    private String idHemocentro;
    private List<Mensagem> mensagens = new ArrayList<>();

    public Chat(String cpfDoador, String idHemocentro) {
        this.cpfDoador = cpfDoador;
        this.idHemocentro = idHemocentro;
    }

    public void enviarMensagem(Mensagem m) {
        mensagens.add(m);
    }
}