package lewis.usuarios.service;


import lewis.usuarios.dto.LoginRequest;
import lewis.usuarios.dto.LoginResponse;
import lewis.usuarios.model.UsuarioModel;

public interface IUsuarioService {
	public LoginResponse login(LoginRequest login);
	public Iterable<UsuarioModel>  findAll() ;

    

}