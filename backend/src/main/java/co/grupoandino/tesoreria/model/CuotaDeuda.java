package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class CuotaDeuda extends BaseEntity {
    private Integer numero;
    private LocalDate fecha;
    @Column(precision = 19, scale = 4)
    private BigDecimal capital;
    @Column(precision = 19, scale = 4)
    private BigDecimal interes;
    private String estado;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "credito_bancario_id")
    private CreditoBancario creditoBancario;

    public Integer getNumero() { return numero; }
    public void setNumero(Integer v) { this.numero = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getCapital() { return capital; }
    public void setCapital(BigDecimal v) { this.capital = v; }
    public BigDecimal getInteres() { return interes; }
    public void setInteres(BigDecimal v) { this.interes = v; }
    public String getEstado() { return estado; }
    public void setEstado(String v) { this.estado = v; }
    public CreditoBancario getCreditoBancario() { return creditoBancario; }
    public void setCreditoBancario(CreditoBancario v) { this.creditoBancario = v; }
}
