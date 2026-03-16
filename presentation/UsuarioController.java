package presentation;

import application.UsuarioCreate;
import domain.Usuario;

public class UsuarioController {
    private UsuarioCreate usuarioCreate;

    public UsuarioController(UsuarioCreate usuarioCreate) {
        this.usuarioCreate = usuarioCreate;
    }

    public void create(Usuario usuario) {
        this.usuarioCreate.execute(usuario);
    }
}
