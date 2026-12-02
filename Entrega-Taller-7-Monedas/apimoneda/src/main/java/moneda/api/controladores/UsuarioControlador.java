package moneda.api.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import moneda.api.dominio.Usuario;
import moneda.api.servicios.UsuarioServicio;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin
public class UsuarioControlador {

    @Autowired
    private UsuarioServicio servicio;

    @GetMapping("/listar")
    public List<Usuario> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtener(@PathVariable int id) {
        var usuarioBuscado = servicio.get(id);
        if (usuarioBuscado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarioBuscado);
    }

    @PostMapping("/agregar")
    public ResponseEntity<Usuario> agregar(@RequestBody Usuario usuario) {
        var nuevo = servicio.agregar(usuario);
        if (nuevo == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/modificar")
    public ResponseEntity<Usuario> modificar(@RequestBody Usuario usuario) {
        var modificado = servicio.actualizar(usuario);
        if (modificado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(modificado);
    }

    @DeleteMapping("/eliminar/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }
}
