package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class CreditoBancario extends BaseEntity {
    private String entidad;
    @Column(precision = 19, scale = 4)
    private BigDecimal monto;
    private String tipoTasa;
    @Column(precision = 19, scale = 4)
    private BigDecimal spread;
    @Column(precision = 19, scale = 4)
    private BigDecimal tasaFija;
    private Integer plazoMeses;
    private String amortizacion;
    private String soporte;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filial_id")
    private Filial filial;

    public String getEntidad() { return entidad; }
    public void setEntidad(String v) { this.entidad = v; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal v) { this.monto = v; }
    public String getTipoTasa() { return tipoTasa; }
    public void setTipoTasa(String v) { this.tipoTasa = v; }
    public BigDecimal getSpread() { return spread; }
    public void setSpread(BigDecimal v) { this.spread = v; }
    public BigDecimal getTasaFija() { return tasaFija; }
    public void setTasaFija(BigDecimal v) { this.tasaFija = v; }
    public Integer getPlazoMeses() { return plazoMeses; }
    public void setPlazoMeses(Integer v) { this.plazoMeses = v; }
    public String getAmortizacion() { return amortizacion; }
    public void setAmortizacion(String v) { this.amortizacion = v; }
    public String getSoporte() { return soporte; }
    public void setSoporte(String v) { this.soporte = v; }
    public Filial getFilial() { return filial; }
    public void setFilial(Filial v) { this.filial = v; }
}
