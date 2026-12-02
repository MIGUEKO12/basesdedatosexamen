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

import moneda.api.dominio.CambioMoneda;
import moneda.api.servicios.CambioMonedaServicio;

@RestController
@RequestMapping("/api/cambiosmoneda")
@CrossOrigin
public class CambioMonedaControlador {

    @Autowired
    private CambioMonedaServicio servicio;

    @GetMapping("/listar")
    public List<CambioMoneda> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CambioMoneda> obtener(@PathVariable int id) {
        var cambioBuscado = servicio.get(id);
        if (cambioBuscado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cambioBuscado);
    }

    @PostMapping("/agregar")
    public ResponseEntity<CambioMoneda> agregar(@RequestBody CambioMoneda cambio) {
        var nuevo = servicio.agregar(cambio);
        if (nuevo == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/modificar")
    public ResponseEntity<CambioMoneda> modificar(@RequestBody CambioMoneda cambio) {
        var modificado = servicio.actualizar(cambio);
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
