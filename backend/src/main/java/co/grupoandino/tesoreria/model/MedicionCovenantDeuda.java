package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class MedicionCovenantDeuda extends BaseEntity {
    private String trimestre;
    @Column(precision = 19, scale = 4)
    private BigDecimal valor;
    private Boolean cumple;
    private Boolean alertaTemprana;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "covenant_deuda_id")
    private CovenantDeuda covenantDeuda;

    public String getTrimestre() { return trimestre; }
    public void setTrimestre(String v) { this.trimestre = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public Boolean getCumple() { return cumple; }
    public void setCumple(Boolean v) { this.cumple = v; }
    public Boolean getAlertaTemprana() { return alertaTemprana; }
    public void setAlertaTemprana(Boolean v) { this.alertaTemprana = v; }
    public CovenantDeuda getCovenantDeuda() { return covenantDeuda; }
    public void setCovenantDeuda(CovenantDeuda v) { this.covenantDeuda = v; }
}
