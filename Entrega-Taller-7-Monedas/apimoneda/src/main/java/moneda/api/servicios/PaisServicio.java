package moneda.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import moneda.api.dominio.Moneda;
import moneda.api.dominio.Pais;
import moneda.api.repositorios.MonedaRepositorio;
import moneda.api.repositorios.PaisRepositorio;

@Service
public class PaisServicio {

    @Autowired
    private PaisRepositorio repositorio;

    @Autowired
    private MonedaRepositorio monedaRepositorio;

    public List<Pais> listar() {
        return repositorio.findAll();
    }

    public Pais get(int id) {
        return repositorio.findById(id).orElse(null);
    }

    public Pais agregar(Pais pais) {
        var moneda = buscarMoneda(pais);
        if (moneda == null) {
            return null;
        }
        pais.setId(0); // id en 0 para que inserte
        pais.setMoneda(moneda);
        return repositorio.save(pais);
    }

    public Pais actualizar(Pais pais) {
        var moneda = buscarMoneda(pais);
        var existente = get(pais.getId());
        if (moneda == null || existente == null) {
            return null;
        }
        // si no llegan las imagenes se dejan las anteriores
        if (pais.getMapa() == null) {
            pais.setMapa(existente.getMapa());
        }
        if (pais.getBandera() == null) {
            pais.setBandera(existente.getBandera());
        }
        pais.setMoneda(moneda);
        return repositorio.save(pais);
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

    private Moneda buscarMoneda(Pais pais) {
        if (pais.getMoneda() == null) {
            return null;
        }
        return monedaRepositorio.findById(pais.getMoneda().getId()).orElse(null);
    }
}
