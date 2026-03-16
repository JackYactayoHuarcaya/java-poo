package application;

import domain.Usuario;
import infrastructure.UsuarioInfrastructure;

public class UsuarioCreate {
    private UsuarioInfrastructure usuarioInfrastructure;

    public UsuarioCreate(UsuarioInfrastructure usuInf) {
        this.usuarioInfrastructure = usuInf;
    }

    public String execute(Usuario usuario) {
        return usuarioInfrastructure.postUsuario(usuario);
    }
}
