package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class LineaPresupuestoDTO {
    private Long id;
    private Long version;
    private String cuenta;
    private String tipo;
    private String centroCosto;
    private BigDecimal valorMensual;
    private Long presupuestoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getCuenta() { return cuenta; }
    public void setCuenta(String v) { this.cuenta = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getCentroCosto() { return centroCosto; }
    public void setCentroCosto(String v) { this.centroCosto = v; }
    public BigDecimal getValorMensual() { return valorMensual; }
    public void setValorMensual(BigDecimal v) { this.valorMensual = v; }
    public Long getPresupuestoId() { return presupuestoId; }
    public void setPresupuestoId(Long v) { this.presupuestoId = v; }
}
