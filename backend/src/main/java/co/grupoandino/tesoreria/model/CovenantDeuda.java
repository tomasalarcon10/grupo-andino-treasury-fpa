package co.grupoandino.tesoreria.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class CovenantDeuda extends BaseEntity {
    private String indicador;
    @Column(precision = 19, scale = 4)
    private BigDecimal limite;
    private String tipoLimite;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "credito_bancario_id")
    private CreditoBancario creditoBancario;

    public String getIndicador() { return indicador; }
    public void setIndicador(String v) { this.indicador = v; }
    public BigDecimal getLimite() { return limite; }
    public void setLimite(BigDecimal v) { this.limite = v; }
    public String getTipoLimite() { return tipoLimite; }
    public void setTipoLimite(String v) { this.tipoLimite = v; }
    public CreditoBancario getCreditoBancario() { return creditoBancario; }
    public void setCreditoBancario(CreditoBancario v) { this.creditoBancario = v; }
}
