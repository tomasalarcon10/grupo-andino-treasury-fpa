package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class LineaPresupuesto extends BaseEntity {
    private String cuenta;
    private String tipo;
    private String centroCosto;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorMensual;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "presupuesto_id")
    private Presupuesto presupuesto;

    public String getCuenta() { return cuenta; }
    public void setCuenta(String v) { this.cuenta = v; }
    public String getTipo() { return tipo; }
    public void setTipo(String v) { this.tipo = v; }
    public String getCentroCosto() { return centroCosto; }
    public void setCentroCosto(String v) { this.centroCosto = v; }
    public BigDecimal getValorMensual() { return valorMensual; }
    public void setValorMensual(BigDecimal v) { this.valorMensual = v; }
    public Presupuesto getPresupuesto() { return presupuesto; }
    public void setPresupuesto(Presupuesto v) { this.presupuesto = v; }
}
