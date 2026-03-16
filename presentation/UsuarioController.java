package presentation;

import java.util.ArrayList;

import application.UsuarioCreate;
import application.UsuarioReadAll;
import domain.Usuario;

public class UsuarioController {
    private UsuarioCreate usuarioCreate;
    private UsuarioReadAll usuarioReadAll;

    public UsuarioController(UsuarioCreate usuarioCreate, UsuarioReadAll usuarioReadAll) {
        this.usuarioCreate = usuarioCreate;
        this.usuarioReadAll = usuarioReadAll;
    }

    public String create(Usuario usuario) {
        return this.usuarioCreate.execute(usuario);
    }

    public ArrayList<Usuario> readAll() {
        return this.usuarioReadAll.execute();
    }
}
