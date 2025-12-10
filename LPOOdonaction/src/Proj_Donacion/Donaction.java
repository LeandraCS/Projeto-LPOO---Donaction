package Proj_Donacion;

public class Donaction {
	public static void main(String[] args) {
		CadastroService cadastro = new CadastroService();
	    AgendamentoService agService = new AgendamentoService();
	    Doador d = new Doador("Maria", "123", "senha", "999",
	    		"55290000", "2000-01-01", "O+", "F");
	    
	    Hemocentro h = new Hemocentro("Hemope Garanhuns", "000111222",
            "adm", "3333", "55290000");
	    cadastro.cadastrarDoador(d);
	    cadastro.cadastrarHemocentro(h);
	    
	    try {
	    	Agendamento ag = agService.agendar(d, h, "2025-07-10", "14:00");
	        System.out.println("Agendamento criado! Ticket: " + ag.getTicket().getCodigo());
	        
	    } catch (RuntimeException e) {
	    	System.out.println("Erro ao realizar agendamento: " + e.getMessage());
	    	}
	    }
	}