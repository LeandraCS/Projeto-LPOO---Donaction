package Proj_Donacion;

public class Agendamento {
	private String cpfDoador;
    private String idHemocentro;
    private String data;
    private String hora;
    private Ticket ticket;
    private String status;

    public Agendamento(String cpfDoador, String idHemocentro, String data, String hora, Ticket ticket) {
        this.cpfDoador = cpfDoador;
        this.idHemocentro = idHemocentro;
        this.data = data;
        this.hora = hora;
        this.ticket = ticket;
        this.status = "AGENDADO";
    }

    public Ticket getTicket() { return ticket; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}


