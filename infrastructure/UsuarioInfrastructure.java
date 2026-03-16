package infrastructure;

import java.util.ArrayList;

import domain.Usuario;
import domain.UsuarioRepository;

public class UsuarioInfrastructure implements UsuarioRepository {
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    @Override
    public ArrayList<Usuario> getUsuarios() {
        return this.usuarios;
    }

    @Override
    public String postUsuario(Usuario usuario) {
        this.usuarios.add(usuario);
        return "usuario agregado";
    }
}
