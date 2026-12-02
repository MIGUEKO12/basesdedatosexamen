package moneda.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import moneda.api.dominio.CambioMoneda;
import moneda.api.dominio.Moneda;
import moneda.api.repositorios.CambioMonedaRepositorio;
import moneda.api.repositorios.MonedaRepositorio;

@Service
public class CambioMonedaServicio {

    @Autowired
    private CambioMonedaRepositorio repositorio;

    @Autowired
    private MonedaRepositorio monedaRepositorio;

    public List<CambioMoneda> listar() {
        return repositorio.findAll();
    }

    public CambioMoneda get(int id) {
        return repositorio.findById(id).orElse(null);
    }

    public CambioMoneda agregar(CambioMoneda cambio) {
        var moneda = buscarMoneda(cambio);
        if (moneda == null) {
            return null;
        }
        cambio.setId(0); // id en 0 para que inserte
        cambio.setMoneda(moneda);
        return repositorio.save(cambio);
    }

    public CambioMoneda actualizar(CambioMoneda cambio) {
        var moneda = buscarMoneda(cambio);
        if (moneda == null || get(cambio.getId()) == null) {
            return null;
        }
        cambio.setMoneda(moneda);
        return repositorio.save(cambio);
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

    // trae la moneda completa a partir del id que llega en el JSON
    private Moneda buscarMoneda(CambioMoneda cambio) {
        if (cambio.getMoneda() == null) {
            return null;
        }
        return monedaRepositorio.findById(cambio.getMoneda().getId()).orElse(null);
    }
}
