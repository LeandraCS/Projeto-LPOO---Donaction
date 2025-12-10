package Proj_Donacion;

public class LoginService {
	public boolean autenticar(Usuario u, String senha) {
	        return u.getSenha().equals(senha);
	    }
	}

