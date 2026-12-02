package moneda.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import moneda.api.dominio.Usuario;
import moneda.api.repositorios.UsuarioRepositorio;

@Service
public class UsuarioServicio {

    @Autowired
    private UsuarioRepositorio repositorio;

    public List<Usuario> listar() {
        return repositorio.findAll();
    }

    public Usuario get(int id) {
        return repositorio.findById(id).orElse(null);
    }

    public Usuario agregar(Usuario usuario) {
        usuario.setId(0); // id en 0 para que inserte
        return repositorio.save(usuario);
    }

    public Usuario actualizar(Usuario usuario) {
        var existente = get(usuario.getId());
        if (existente == null) {
            return null;
        }
        // si no llegan clave o foto se dejan las anteriores
        if (usuario.getClave() == null) {
            usuario.setClave(existente.getClave());
        }
        if (usuario.getFoto() == null) {
            usuario.setFoto(existente.getFoto());
        }
        return repositorio.save(usuario);
    }

    public boolean eliminar(int id) {
        try {
            if (repositorio.existsById(id)) {
                repositorio.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception ex) {
            return false;
        }
    }
}
