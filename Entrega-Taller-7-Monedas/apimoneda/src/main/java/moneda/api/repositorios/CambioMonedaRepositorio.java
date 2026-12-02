package moneda.api.repositorios;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import moneda.api.dominio.CambioMoneda;

@Repository
public interface CambioMonedaRepositorio extends JpaRepository<CambioMoneda, Integer> {

    // cambios por id de moneda
    @Query("SELECT c FROM CambioMoneda c " +
           "WHERE c.moneda.id = ?1 " +
           "AND c.fecha BETWEEN ?2 AND ?3 " +
           "ORDER BY c.fecha ASC")
    public List<CambioMoneda> listarPorPeriodo(int idMoneda, LocalDate desde, LocalDate hasta);

    // cambios por sigla de moneda
    @Query("SELECT c FROM CambioMoneda c " +
           "WHERE c.moneda.sigla = ?1 " +
           "AND c.fecha BETWEEN ?2 AND ?3 " +
           "ORDER BY c.fecha ASC")
    public List<CambioMoneda> listarPorPeriodoSigla(String sigla, LocalDate desde, LocalDate hasta);
}
