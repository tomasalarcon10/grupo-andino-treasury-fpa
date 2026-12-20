package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Exposicion extends BaseEntity {
    private String descripcion;
    private String proveedorExterior;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorUsd;
    private LocalDate fechaPago;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filial_id")
    private Filial filial;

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
    public Filial getFilial() { return filial; }
    public void setFilial(Filial v) { this.filial = v; }
}
