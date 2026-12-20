package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class ValoracionForward extends BaseEntity {
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal trm;
    @Column(precision = 19, scale = 4)
    private BigDecimal valorMercado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "forward_id")
    private Forward forward;

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getTrm() { return trm; }
    public void setTrm(BigDecimal v) { this.trm = v; }
    public BigDecimal getValorMercado() { return valorMercado; }
    public void setValorMercado(BigDecimal v) { this.valorMercado = v; }
    public Forward getForward() { return forward; }
    public void setForward(Forward v) { this.forward = v; }
}
