package Proj_Donacion;

import java.util.ArrayList;
import java.util.List;
public class Hemocentro extends Usuario {
	
	private List<Postagem> postagens = new ArrayList<>();
	private EstoqueSanguineo estoque = new EstoqueSanguineo();
	public Hemocentro(String nome, String cnpj, String senha, String telefone, String cep) {
	        super(nome, cnpj, senha, telefone, cep, null);
	    }

	    public EstoqueSanguineo getEstoque() { return estoque; }

	    public void adicionarPostagem(Postagem p) {
	        postagens.add(p);
	    }
	    }