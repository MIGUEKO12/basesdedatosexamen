package moneda.api.dominio.dtos;

import java.time.LocalDate;

public class FiltroPeriodoDto {

    private LocalDate desde;
    private LocalDate hasta;
    private Integer idMoneda;
    private String sigla;

    public FiltroPeriodoDto() {
    }

    public FiltroPeriodoDto(LocalDate desde, LocalDate hasta, Integer idMoneda, String sigla) {
        this.desde = desde;
        this.hasta = hasta;
        this.idMoneda = idMoneda;
        this.sigla = sigla;
    }

    public LocalDate getDesde() { return desde; }
    public void setDesde(LocalDate desde) { this.desde = desde; }

    public LocalDate getHasta() { return hasta; }
    public void setHasta(LocalDate hasta) { this.hasta = hasta; }

    public Integer getIdMoneda() { return idMoneda; }
    public void setIdMoneda(Integer idMoneda) { this.idMoneda = idMoneda; }

    public String getSigla() { return sigla; }
    public void setSigla(String sigla) { this.sigla = sigla; }
}
