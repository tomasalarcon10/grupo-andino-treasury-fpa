package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class CovenantDeudaDTO {
    private Long id;
    private Long version;
    private String indicador;
    private BigDecimal limite;
    private String tipoLimite;
    private Long creditoBancarioId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getIndicador() { return indicador; }
    public void setIndicador(String v) { this.indicador = v; }
    public BigDecimal getLimite() { return limite; }
    public void setLimite(BigDecimal v) { this.limite = v; }
    public String getTipoLimite() { return tipoLimite; }
    public void setTipoLimite(String v) { this.tipoLimite = v; }
    public Long getCreditoBancarioId() { return creditoBancarioId; }
    public void setCreditoBancarioId(Long v) { this.creditoBancarioId = v; }
}
