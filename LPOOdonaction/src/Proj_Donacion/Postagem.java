package Proj_Donacion;

import java.util.ArrayList;
import java.util.List;

public class Postagem {
    private String titulo;
    private String corpo;
    private List<Foto> fotos = new ArrayList<>();

    public Postagem(String titulo, String corpo) {
        this.titulo = titulo;
        this.corpo = corpo;
    }

    public void addFoto(Foto f) {
        fotos.add(f);
    }
}
