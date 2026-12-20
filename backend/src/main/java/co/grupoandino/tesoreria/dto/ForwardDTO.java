package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ForwardDTO {
    private Long id;
    private Long version;
    private String banco;
    private BigDecimal nominalUsd;
    private BigDecimal tasaPactada;
    private LocalDate fechaVencimiento;
    private String estado;
    private String logoBanco;
    private Long exposicionId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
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
    public Long getExposicionId() { return exposicionId; }
    public void setExposicionId(Long v) { this.exposicionId = v; }
}
