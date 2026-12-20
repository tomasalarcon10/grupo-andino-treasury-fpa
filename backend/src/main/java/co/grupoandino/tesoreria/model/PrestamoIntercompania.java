package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class PrestamoIntercompania extends BaseEntity {
    private String filialOtorgante;
    @Column(precision = 19, scale = 4)
    private BigDecimal monto;
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal tasa;
    private Boolean aprobadoTesoreria;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "filial_id")
    private Filial filial;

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
    public Filial getFilial() { return filial; }
    public void setFilial(Filial v) { this.filial = v; }
}
