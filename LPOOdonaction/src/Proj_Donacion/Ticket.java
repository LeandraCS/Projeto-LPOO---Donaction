package Proj_Donacion;

public class Ticket {
	private String codigo;
	private String cpfDoador;
	private String nomeDoador;
	private String data;
	private String hora;
	private String local;
	private String status;
	
	public Ticket(String codigo, String cpfDoador, String nomeDoador, String data, String hora, String local) {
		this.codigo = codigo;
	    this.cpfDoador = cpfDoador;
	    this.nomeDoador = nomeDoador;
	    this.data = data;
	    this.hora = hora;
	    this.local = local;
	    this.status = "AGENDADO";
	    }
	
	public String getCodigo() { return codigo; }
	}