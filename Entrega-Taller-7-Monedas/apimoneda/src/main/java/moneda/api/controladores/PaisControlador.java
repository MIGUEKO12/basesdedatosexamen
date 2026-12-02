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

import moneda.api.dominio.Pais;
import moneda.api.servicios.PaisServicio;

@RestController
@RequestMapping("/api/paises")
@CrossOrigin
public class PaisControlador {

    @Autowired
    private PaisServicio servicio;

    @GetMapping("/listar")
    public List<Pais> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pais> obtener(@PathVariable int id) {
        var paisBuscado = servicio.get(id);
        if (paisBuscado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(paisBuscado);
    }

    @PostMapping("/agregar")
    public ResponseEntity<Pais> agregar(@RequestBody Pais pais) {
        var nuevo = servicio.agregar(pais);
        if (nuevo == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/modificar")
    public ResponseEntity<Pais> modificar(@RequestBody Pais pais) {
        var modificado = servicio.actualizar(pais);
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
