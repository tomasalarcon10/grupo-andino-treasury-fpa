package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class LotePago extends BaseEntity {
    private String codigo;
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorTotal;
    private String estado;
    private String soporte;

    public String getCodigo() { return codigo; }
    public void setCodigo(String v) { this.codigo = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal v) { this.valorTotal = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getSoporte() { return soporte; }
    public void setSoporte(String v) { this.soporte = v; }
}
