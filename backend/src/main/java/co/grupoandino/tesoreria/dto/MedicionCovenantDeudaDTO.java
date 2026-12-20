package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class MedicionCovenantDeudaDTO {
    private Long id;
    private Long version;
    private String trimestre;
    private BigDecimal valor;
    private Boolean cumple;
    private Boolean alertaTemprana;
    private Long covenantDeudaId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getTrimestre() { return trimestre; }
    public void setTrimestre(String v) { this.trimestre = v; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal v) { this.valor = v; }
    public Boolean getCumple() { return cumple; }
    public void setCumple(Boolean v) { this.cumple = v; }
    public Boolean getAlertaTemprana() { return alertaTemprana; }
    public void setAlertaTemprana(Boolean v) { this.alertaTemprana = v; }
    public Long getCovenantDeudaId() { return covenantDeudaId; }
    public void setCovenantDeudaId(Long v) { this.covenantDeudaId = v; }
}
