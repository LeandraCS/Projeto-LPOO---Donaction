package Proj_Donacion;

public class AgendamentoService {
	public Agendamento agendar(Doador d, Hemocentro h, String data, String hora) {
		if (!RestricoesDoacao.podeDoar(d)) {
			throw new RuntimeException("Doador ainda está no período de restrição!");
        }

        String codigo = GeradorCodigo.gerarTicket();
        Ticket t = new Ticket(codigo, d.getCpf(), d.getNome(), data, hora, h.getNome());

        return new Agendamento(d.getCpf(), h.getCpf(), data, hora, t);
    }
}


}
