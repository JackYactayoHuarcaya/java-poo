package domain;

import java.util.ArrayList;

public interface UsuarioRepository {
    public ArrayList<Usuario> getUsuarios();

    public String postUsuario(Usuario usuario);
}