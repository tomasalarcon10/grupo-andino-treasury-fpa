package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ValoracionForwardDTO {
    private Long id;
    private Long version;
    private LocalDate fecha;
    private BigDecimal trm;
    private BigDecimal valorMercado;
    private Long forwardId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate v) { this.fecha = v; }
    public BigDecimal getTrm() { return trm; }
    public void setTrm(BigDecimal v) { this.trm = v; }
    public BigDecimal getValorMercado() { return valorMercado; }
    public void setValorMercado(BigDecimal v) { this.valorMercado = v; }
    public Long getForwardId() { return forwardId; }
    public void setForwardId(Long v) { this.forwardId = v; }
}
