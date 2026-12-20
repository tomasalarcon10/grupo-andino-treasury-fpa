package co.grupoandino.tesoreria.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class AprobacionLoteDTO {
    private Long id;
    private Long version;
    private String aprobador;
    private LocalDateTime fecha;
    private String decision;
    private Long lotePagoId;

    public Long getId() { return id; }
    public void setId(Long v) { this.id = v; }
    public Long getVersion() { return version; }
    public void setVersion(Long v) { this.version = v; }
    public String getAprobador() { return aprobador; }
    public void setAprobador(String v) { this.aprobador = v; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime v) { this.fecha = v; }
    public String getDecision() { return decision; }
    public void setDecision(String v) { this.decision = v; }
    public Long getLotePagoId() { return lotePagoId; }
    public void setLotePagoId(Long v) { this.lotePagoId = v; }
}
