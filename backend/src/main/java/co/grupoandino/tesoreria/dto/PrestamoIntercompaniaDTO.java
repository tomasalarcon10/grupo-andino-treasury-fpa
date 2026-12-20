package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PrestamoIntercompaniaDTO {
    private Long id;
    private Long version;
    private String filialOtorgante;
    private BigDecimal monto;
    private LocalDate fecha;
    private BigDecimal tasa;
    private Boolean aprobadoTesoreria;
    private String estado;
    private Long filialId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getFilialOtorgante() { return filialOtorgante; }
    public void setFilialOtorgante(String v) { this.filialOtorgante = v; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal v) { this.monto = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getTasa() { return tasa; }
    public void setTasa(BigDecimal v) { this.tasa = v; }
    public Boolean getAprobadoTesoreria() { return aprobadoTesoreria; }
    public void setAprobadoTesoreria(Boolean v) { this.aprobadoTesoreria = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getFilialId() { return filialId; }
    public void setFilialId(Long v) { this.filialId = v; }
}
