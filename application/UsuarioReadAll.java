package application;

import java.util.ArrayList;

import domain.Usuario;
import infrastructure.UsuarioInfrastructure;

public class UsuarioReadAll {
    private UsuarioInfrastructure usuarioInfrastructure;

    public UsuarioReadAll(UsuarioInfrastructure usuInf) {
        this.usuarioInfrastructure = usuInf;
    }

    public ArrayList<Usuario> execute() {
        return this.usuarioInfrastructure.getUsuarios();
    }
}
