package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class EjecucionMensual extends BaseEntity {
    private Integer mes;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorReal;
    @Column(length = 2000)
    private String justificacion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "linea_presupuesto_id")
    private LineaPresupuesto lineaPresupuesto;

    public Integer getMes() { return mes; }
    public void setMes(Integer v) { this.mes = v; }
    public BigDecimal getValorReal() { return valorReal; }
    public void setValorReal(BigDecimal v) { this.valorReal = v; }
    public String getJustificacion() { return justificacion; }
    public void setJustificacion(String v) { this.justificacion = v; }
    public LineaPresupuesto getLineaPresupuesto() { return lineaPresupuesto; }
    public void setLineaPresupuesto(LineaPresupuesto v) { this.lineaPresupuesto = v; }
}
