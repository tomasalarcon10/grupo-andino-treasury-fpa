package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CreditoBancarioDTO {
    private Long id;
    private Long version;
    private String entidad;
    private BigDecimal monto;
    private String tipoTasa;
    private BigDecimal spread;
    private BigDecimal tasaFija;
    private Integer plazoMeses;
    private String amortizacion;
    private String soporte;
    private Long filialId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getFilialId() { return filialId; }
    public void setFilialId(Long v) { this.filialId = v; }
}
