package moneda.api.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import moneda.api.dominio.Moneda;

@Repository
public interface MonedaRepositorio extends JpaRepository<Moneda, Integer> {

}
