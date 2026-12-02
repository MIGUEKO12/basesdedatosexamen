package moneda.api.controladores;

import java.util.List;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import moneda.api.dominio.CambioMoneda;
import moneda.api.dominio.Moneda;
import moneda.api.dominio.dtos.FiltroPeriodoDto;
import moneda.api.servicios.MonedaServicio;

@RestController
@RequestMapping("/api/monedas")
@CrossOrigin
public class MonedaControlador {

    @Autowired
    private MonedaServicio servicio;

    @GetMapping("/listar")
    public List<Moneda> listar() {
        return servicio.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Moneda> obtener(@PathVariable int id) {
        var monedaBuscada = servicio.get(id);
        if (monedaBuscada == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(monedaBuscada);
    }

    @PostMapping("/agregar")
    public ResponseEntity<Moneda> agregar(@RequestBody Moneda moneda) {
        var nuevo = servicio.agregar(moneda);
        if (nuevo == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(nuevo);
    }

    @PutMapping("/modificar")
    public ResponseEntity<Moneda> modificar(@RequestBody Moneda moneda) {
        var modificado = servicio.actualizar(moneda);
        if (modificado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(modificado);
    }

    @DeleteMapping("/eliminar/{id}")
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }

    // filtro en el body (desde, hasta y idMoneda o sigla)
    @GetMapping("/listarporperiodo")
    public ResponseEntity<List<CambioMoneda>> listarPorPeriodo(@RequestBody FiltroPeriodoDto filtro) {
        var cambios = servicio.listarPorPeriodo(filtro);
        if (cambios == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(cambios);
    }

    // filtro por id de moneda, fechas en la URL
    @GetMapping("/listarporperiodo/{idMoneda}")
    public ResponseEntity<List<CambioMoneda>> listarPorPeriodoId(
            @PathVariable int idMoneda,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return listarPorPeriodo(new FiltroPeriodoDto(desde, hasta, idMoneda, null));
    }
}
