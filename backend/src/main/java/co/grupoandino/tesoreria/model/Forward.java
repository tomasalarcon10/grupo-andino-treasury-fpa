package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Forward extends BaseEntity {
    private String banco;
    @Column(precision = 19, scale = 4)
    private BigDecimal nominalUsd;
    @Column(precision = 19, scale = 4)
    private BigDecimal tasaPactada;
    private LocalDate fechaVencimiento;
    private String estado;
    private String logoBanco;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exposicion_id")
    private Exposicion exposicion;

    public String getBanco() { return banco; }
    public void setBanco(String v) { this.banco = v; }
    public BigDecimal getNominalUsd() { return nominalUsd; }
    public void setNominalUsd(BigDecimal v) { this.nominalUsd = v; }
    public BigDecimal getTasaPactada() { return tasaPactada; }
    public void setTasaPactada(BigDecimal v) { this.tasaPactada = v; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate v) { this.fechaVencimiento = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public String getLogoBanco() { return logoBanco; }
    public void setLogoBanco(String v) { this.logoBanco = v; }
    public Exposicion getExposicion() { return exposicion; }
    public void setExposicion(Exposicion v) { this.exposicion = v; }
}
