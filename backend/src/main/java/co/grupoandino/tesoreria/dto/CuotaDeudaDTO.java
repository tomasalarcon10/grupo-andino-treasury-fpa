package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CuotaDeudaDTO {
    private Long id;
    private Long version;
    private Integer numero;
    private LocalDate fecha;
    private BigDecimal capital;
    private BigDecimal interes;
    private String estado;
    private Long creditoBancarioId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public Integer getNumero() { return numero; }
    public void setNumero(Integer v) { this.numero = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getCapital() { return capital; }
    public void setCapital(BigDecimal v) { this.capital = v; }
    public BigDecimal getInteres() { return interes; }
    public void setInteres(BigDecimal v) { this.interes = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getCreditoBancarioId() { return creditoBancarioId; }
    public void setCreditoBancarioId(Long v) { this.creditoBancarioId = v; }
}
