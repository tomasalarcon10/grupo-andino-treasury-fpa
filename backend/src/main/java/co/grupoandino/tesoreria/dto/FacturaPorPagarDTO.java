package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class FacturaPorPagarDTO {
    private Long id;
    private Long version;
    private String numero;
    private String filial;
    private LocalDate fecha;
    private BigDecimal valor;
    private LocalDate vencimiento;
    private LocalDate fechaPago;
    private String estado;
    private String lote;
    private Long proveedorId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getProveedorId() { return proveedorId; }
    public void setProveedorId(Long v) { this.proveedorId = v; }
}
