package Proj_Donacion;

public abstract class Usuario {
	protected String nome;
	protected String cpf;
	protected String senha;
	protected String telefone;
	protected String cep;
	protected String dataNascimento;
	
	public Usuario(String nome, String cpf, String senha, String telefone, String cep, String dataNascimento) {
		this.nome = nome;
	    this.cpf = cpf;
	    this.senha = senha;
	    this.telefone = telefone;
	    this.cep = cep;
	    this.dataNascimento = dataNascimento;
	    }
	
	public String getCpf() { return cpf; }
	public String getNome() { return nome; }
	public String getSenha() { return senha; }

	public void setTelefone(String telefone) { this.telefone = telefone; }
	public void setCep(String cep) { this.cep = cep; }
	
	}

