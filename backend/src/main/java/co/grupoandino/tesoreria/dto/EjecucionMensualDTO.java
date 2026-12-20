package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class EjecucionMensualDTO {
    private Long id;
    private Long version;
    private Integer mes;
    private BigDecimal valorReal;
    private String justificacion;
    private Long lineaPresupuestoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public Integer getMes() { return mes; }
    public void setMes(Integer v) { this.mes = v; }
    public BigDecimal getValorReal() { return valorReal; }
    public void setValorReal(BigDecimal v) { this.valorReal = v; }
    public String getJustificacion() { return justificacion; }
    public void setJustificacion(String v) { this.justificacion = v; }
    public Long getLineaPresupuestoId() { return lineaPresupuestoId; }
    public void setLineaPresupuestoId(Long v) { this.lineaPresupuestoId = v; }
}
