package moneda.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import moneda.api.dominio.CambioMoneda;
import moneda.api.dominio.Moneda;
import moneda.api.dominio.dtos.FiltroPeriodoDto;
import moneda.api.repositorios.CambioMonedaRepositorio;
import moneda.api.repositorios.MonedaRepositorio;

@Service
public class MonedaServicio {

    @Autowired
    private MonedaRepositorio repositorio;

    @Autowired
    private CambioMonedaRepositorio cambioRepositorio;

    public List<Moneda> listar() {
        return repositorio.findAll();
    }

    public Moneda get(int id) {
        return repositorio.findById(id).orElse(null);
    }

    public Moneda agregar(Moneda moneda) {
        moneda.setId(0); // id en 0 para que inserte
        return repositorio.save(moneda);
    }

    public Moneda actualizar(Moneda moneda) {
        var existente = get(moneda.getId());
        if (existente == null) {
            return null;
        }
        // si no llega la imagen se deja la anterior
        if (moneda.getImagen() == null) {
            moneda.setImagen(existente.getImagen());
        }
        return repositorio.save(moneda);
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

    // cambios de una moneda entre dos fechas, por id o por sigla
    public List<CambioMoneda> listarPorPeriodo(FiltroPeriodoDto filtro) {
        if (filtro == null || filtro.getDesde() == null || filtro.getHasta() == null) {
            return null;
        }
        if (filtro.getIdMoneda() != null) {
            return cambioRepositorio.listarPorPeriodo(filtro.getIdMoneda(), filtro.getDesde(), filtro.getHasta());
        }
        if (filtro.getSigla() != null && !filtro.getSigla().isBlank()) {
            return cambioRepositorio.listarPorPeriodoSigla(filtro.getSigla(), filtro.getDesde(), filtro.getHasta());
        }
        return null;
    }
}
