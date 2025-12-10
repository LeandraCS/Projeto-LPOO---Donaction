package Proj_Donacion;

public class Doador extends Usuario {
    private String tipoSanguineo;
    private String sexo;
    private String ultimaDoacao;
    
    public Doador(String nome, String cpf, String senha, String telefone, String cep, 
    		String dataNascimento,String tipoSanguineo, String sexo) {
    	super(nome, cpf, senha, telefone, cep, dataNascimento);
        this.tipoSanguineo = tipoSanguineo;
        this.sexo = sexo;
        }
    
    public String getTipoSanguineo() { return tipoSanguineo; }
    public String getSexo() { return sexo; }
    public String getUltimaDoacao() { return ultimaDoacao; }

    public void setUltimaDoacao(String data) {
        this.ultimaDoacao = data;
    }
}
