package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ExposicionDTO {
    private Long id;
    private Long version;
    private String descripcion;
    private String proveedorExterior;
    private BigDecimal valorUsd;
    private LocalDate fechaPago;
    private String estado;
    private Long filialId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getProveedorExterior() { return proveedorExterior; }
    public void setProveedorExterior(String v) { this.proveedorExterior = v; }
    public BigDecimal getValorUsd() { return valorUsd; }
    public void setValorUsd(BigDecimal v) { this.valorUsd = v; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate v) { this.fechaPago = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public Long getFilialId() { return filialId; }
    public void setFilialId(Long v) { this.filialId = v; }
}
