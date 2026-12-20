package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class FacturaPorPagar extends BaseEntity {
    private String numero;
    private String filial;
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    private LocalDate vencimiento;
    private LocalDate fechaPago;
    private String estado;
    private String lote;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;

    public String getNumero() { return numero; }
    public void setNumero(String v) { this.numero = v; }
    public String getFilial() { return filial; }
    public void setFilial(String v) { this.filial = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public LocalDate getVencimiento() { return vencimiento; }
    public void setVencimiento(LocalDate v) { this.vencimiento = v; }
    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate v) { this.fechaPago = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getLote() { return lote; }
    public void setLote(String v) { this.lote = v; }
    public Proveedor getProveedor() { return proveedor; }
    public void setProveedor(Proveedor v) { this.proveedor = v; }
}
